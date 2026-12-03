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

// Läser frågor från en CSV-fil och gör om varje rad till ett Question-objekt.
public class CsvQuestionRepository implements QuestionRepository {

    // Alla frågor som lästs in från filen.
    private final List<Question> questions;

    // Läser filen direkt när objektet skapas.
    public CsvQuestionRepository(Path csvFile) {
        this.questions = readQuestions(csvFile);
    }

    @Override
    public List<Question> getAll() {
        // copyOf gör en kopia så att listan inte kan ändras utifrån.
        return List.copyOf(questions);
    }

    @Override
    public List<Question> getByCategory(Category category) {
        if (category == null) {
            throw new IllegalArgumentException("Kategori saknas");
        }

        // Samlar de frågor som har samma kategori.
        List<Question> result = new ArrayList<>();
        for (Question question : questions) {
            if (question.category() == category) {
                result.add(question);
            }
        }
        return List.copyOf(result);
    }

    // Läser hela filen och kontrollerar att innehållet går att använda.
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

        // Filen läses som UTF-8 så att å, ä och ö fungerar.
        List<String> lines;
        try {
            lines = Files.readAllLines(csvFile, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalArgumentException("Kunde inte läsa CSV-filen: " + csvFile, e);
        }

        List<Question> loaded = new ArrayList<>();
        // Håller reda på fråge-ID så att samma ID inte kan förekomma två gånger.
        Set<Integer> questionIds = new HashSet<>();

        int lineNumber = 0;
        for (String line : lines) {
            lineNumber++;
            // Tar bort ett osynligt BOM-tecken om det ligger först i filen.
            if (lineNumber == 1 && line.startsWith("\uFEFF")) {
                line = line.substring(1);
            }
            // Tomma rader hoppas över.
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

    // Gör om en rad till en fråga. Fälten är åtskilda med semikolon.
    private Question parseLine(String line, int lineNumber, Set<Integer> questionIds) {
        // -1 behåller tomma fält i slutet av raden.
        String[] parts = line.split(";", -1);
        if (parts.length != 9) {
            throw new IllegalArgumentException("Rad " + lineNumber + " ska ha 9 fält");
        }

        // Ordningen är: fråge-ID, kategori-ID, kategorinamn, fråga, fyra svar, rätt index.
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

        // add ger false om ID:t redan finns.
        if (!questionIds.add(questionId)) {
            throw new IllegalArgumentException("Rad " + lineNumber + ": fråge-ID " + questionId + " finns redan");
        }

        // Kategorinamnet måste finnas och ha rätt kategori-ID.
        Category category = findCategory(categoryName, lineNumber);
        int expectedCategoryId = expectedCategoryId(category);
        if (categoryId != expectedCategoryId) {
            throw new IllegalArgumentException(
                    "Rad " + lineNumber + ": " + categoryName + " ska ha kategori-ID " + expectedCategoryId
            );
        }

        // Inget av de fyra svaren får vara tomt.
        for (String option : options) {
            if (option.isBlank()) {
                throw new IllegalArgumentException("Rad " + lineNumber + ": svarsalternativ saknas");
            }
        }

        try {
            return new Question(text, options, correctIndex, category);
        } catch (IllegalArgumentException e) {
            // Lägger till radnumret så att felet går att hitta i filen.
            throw new IllegalArgumentException("Rad " + lineNumber + ": " + e.getMessage(), e);
        }
    }

    // Varje kategori har ett eget fast ID.
    private int expectedCategoryId(Category category) {
        return switch (category) {
            case GEOGRAFI -> 1;
            case HISTORIA -> 2;
            case SPORT -> 3;
            case VETENSKAP -> 4;
            case ALLMANBILDNING -> 5;
        };
    }

    // Letar upp enum-värdet som har samma visningsnamn som i filen.
    private Category findCategory(String name, int lineNumber) {
        for (Category category : Category.values()) {
            if (category.getDisplayName().equals(name)) {
                return category;
            }
        }
        throw new IllegalArgumentException("Rad " + lineNumber + ": okänd kategori " + name);
    }

    // Läser ett ID och kräver att det är ett heltal större än 0.
    private int parseId(String value, int lineNumber, String fieldName) {
        int number = parseInt(value, lineNumber, fieldName);
        if (number <= 0) {
            throw new IllegalArgumentException("Rad " + lineNumber + ": " + fieldName + " måste vara större än 0");
        }
        return number;
    }

    // Läser indexet för det rätta svaret. Question kontrollerar att det är 0-3.
    private int parseIndex(String value, int lineNumber) {
        return parseInt(value, lineNumber, "index för rätt svar");
    }

    // Gör om text till ett heltal och ger ett tydligt fel om det inte går.
    private int parseInt(String value, int lineNumber, String fieldName) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Rad " + lineNumber + ": ogiltigt " + fieldName);
        }
    }
}
