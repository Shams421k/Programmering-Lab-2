package repository;

import model.Category;
import model.Question;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// Läser frågor från en CSV-fil med semikolon och UTF-8.
public class CsvQuestionRepository implements QuestionRepository {

    private final List<Question> questions;

    public CsvQuestionRepository(Path csvFile) {
        this.questions = readQuestions(csvFile);
    }

    @Override
    public List<Question> getAll() {
        return List.copyOf(questions);
    }

    @Override
    public List<Question> getByCategory(Category category) {
        if (category == null) {
            throw new IllegalArgumentException("Kategori saknas");
        }

        List<Question> result = new ArrayList<>();
        for (Question question : questions) {
            if (question.category() == category) {
                result.add(question);
            }
        }
        return List.copyOf(result);
    }

    private List<Question> readQuestions(Path csvFile) {
        if (csvFile == null) {
            throw new IllegalArgumentException("Sökväg till CSV-fil saknas");
        }
        if (!Files.exists(csvFile)) {
            throw new IllegalArgumentException("CSV-filen finns inte: " + csvFile);
        }
        if (!Files.isRegularFile(csvFile)) {
            throw new IllegalArgumentException("Sökvägen är inte en fil: " + csvFile);
        }

        List<String> lines;
        try {
            lines = Files.readAllLines(csvFile, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalArgumentException("Kunde inte läsa CSV-filen: " + csvFile, e);
        }

        List<Question> loaded = new ArrayList<>();
        Set<Integer> questionIds = new HashSet<>();

        int lineNumber = 0;
        for (String line : lines) {
            lineNumber++;
            if (lineNumber == 1 && line.startsWith("\uFEFF")) {
                line = line.substring(1);
            }
            if (line.isBlank()) {
                continue;
            }
            loaded.add(parseLine(line, lineNumber, questionIds));
        }

        if (loaded.isEmpty()) {
            throw new IllegalArgumentException("CSV-filen innehåller inga frågor");
        }
        return List.copyOf(loaded);
    }

    private Question parseLine(String line, int lineNumber, Set<Integer> questionIds) {
        String[] parts = line.split(";", -1);
        if (parts.length != 9) {
            throw new IllegalArgumentException("Rad " + lineNumber + " ska ha 9 fält");
        }

        int questionId = parseId(parts[0], lineNumber, "fråge-ID");
        int categoryId = parseId(parts[1], lineNumber, "kategori-ID");
        String categoryName = parts[2].trim();
        String text = parts[3].trim();
        List<String> options = List.of(
                parts[4].trim(),
                parts[5].trim(),
                parts[6].trim(),
                parts[7].trim()
        );
        int correctIndex = parseIndex(parts[8], lineNumber);

        if (!questionIds.add(questionId)) {
            throw new IllegalArgumentException("Rad " + lineNumber + ": fråge-ID " + questionId + " finns redan");
        }

        Category category = findCategory(categoryName, lineNumber);
        int expectedCategoryId = expectedCategoryId(category);
        if (categoryId != expectedCategoryId) {
            throw new IllegalArgumentException(
                    "Rad " + lineNumber + ": " + categoryName + " ska ha kategori-ID " + expectedCategoryId
            );
        }

        for (String option : options) {
            if (option.isBlank()) {
                throw new IllegalArgumentException("Rad " + lineNumber + ": svarsalternativ saknas");
            }
        }

        try {
            return new Question(text, options, correctIndex, category);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Rad " + lineNumber + ": " + e.getMessage(), e);
        }
    }

    // Kategori-ID är fasta för de fem kategorierna och unika.
    private int expectedCategoryId(Category category) {
        return switch (category) {
            case GEOGRAFI -> 1;
            case HISTORIA -> 2;
            case SPORT -> 3;
            case VETENSKAP -> 4;
            case ALLMANBILDNING -> 5;
        };
    }

    private Category findCategory(String name, int lineNumber) {
        for (Category category : Category.values()) {
            if (category.getDisplayName().equals(name)) {
                return category;
            }
        }
        throw new IllegalArgumentException("Rad " + lineNumber + ": okänd kategori " + name);
    }

    private int parseId(String value, int lineNumber, String fieldName) {
        int number = parseInt(value, lineNumber, fieldName);
        if (number <= 0) {
            throw new IllegalArgumentException("Rad " + lineNumber + ": " + fieldName + " måste vara större än 0");
        }
        return number;
    }

    private int parseIndex(String value, int lineNumber) {
        return parseInt(value, lineNumber, "index för rätt svar");
    }

    private int parseInt(String value, int lineNumber, String fieldName) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Rad " + lineNumber + ": ogiltigt " + fieldName);
        }
    }
}
