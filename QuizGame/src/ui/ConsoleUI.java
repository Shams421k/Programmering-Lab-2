
package ui;
import java.util.List;

import model.AnswerResult;
import model.Category;
import model.GameResult;
import model.Question;

public class ConsoleUI {

    private final InputHandler inputHandler;

    public ConsoleUI(InputHandler inputHandler) {
        this.inputHandler = inputHandler;
    }

    private boolean isValidTextInput(String input) {
        return input.matches("[a-zA-ZåäöÅÄÖ0-9]+");
    }

    public String getPlayerName() {
        while (true) {
            System.out.print(ConsoleColors.prompt("Ange ditt namn: "));
            String name = inputHandler.getTextInput();

            if (!name.isEmpty() && isValidTextInput(name)) {
                return name;
            }

            invalidInputMessage(
                    "Ogiltigt namn. Vänligen ange ett giltigt namn.");
        }
    }

    public Category chooseCategory() {
        Category[] categories = Category.values();
        int allOption = categories.length + 1;

        System.out.println();
        System.out.println("Välj kategori:");
        for (int i = 0; i < categories.length; i++) {
            System.out.println("  " + (i + 1) + ". " + categories[i].getDisplayName());
        }
        System.out.println("  " + allOption + ". Alla kategorier");

        int choice = inputHandler.getValidInt("Ditt val: ", 1, allOption);
        // null betyder att spelaren valt alla frågor.
        if (choice == allOption) {
            return null;
        }
        return categories[choice - 1];
    }

        public int askQuestion(Question question, int number, int total) {
        System.out.println();
        informationMessage("Fråga " + number + " av " + total);
        System.out.println(question.text());

        List<String> options = question.options();
        for (int i = 0; i < options.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + options.get(i));
        }

        int answer = inputHandler.getValidInt("Ditt svar: ", 1, options.size());
        return answer - 1;
    }

        public void correctQuestion(AnswerResult result) {
        if (result.correct()) {
            System.out.println(ConsoleColors.correct("Rätt! +" + result.points() + " poäng"));
        } else {
            System.out.println(ConsoleColors.incorrect("Fel. Rätt svar var: " + result.question().getCorrectAnswer()));
        }
    }

        public void showResults(GameResult result) {
        int total = result.getAnswers().size();
        double seconds = result.getTotalTimeMs() / 1000.0;

        System.out.println();
        informationMessage("=== Resultat ===");
        System.out.println("Spelare:    " + result.getPlayer().name());
        System.out.println("Poäng:      " + result.getTotalPoints());
        System.out.println("Rätt svar:  " + result.getCorrectCount() + " av " + total);
        System.out.printf("Total tid:  %.1f sekunder%n", seconds);
    }

    public void informationMessage(String message) {
        System.out.println(ConsoleColors.info(message));
    }

    public void invalidInputMessage(String message) {
        System.out.println(ConsoleColors.error(message));
    }
}
