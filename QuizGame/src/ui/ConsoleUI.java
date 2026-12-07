package ui;

import model.Category;
import model.GameResult;
import model.Question;

public class ConsoleUI {

    private final InputHandler inputHandler;

    public ConsoleUI(InputHandler inputHandler) {
        this.inputHandler = inputHandler;
    }

    /*
     * Hjälpmetoder
     */

    private boolean isValidTextInput(String input) {
        return input.matches("[a-zA-ZåäöÅÄÖ0-9]+");
    }

    /*
     * Start av spel
     */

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
            System.out.println(
                    (i + 1) + ". "
                    + categories[i].getDisplayName());
        }

        System.out.println(
                allOption + ". Alla kategorier");

        int choice = inputHandler.getValidInt(
                "Ditt val: ",
                1,
                allOption);

        if (choice == allOption) {
            return null;
        }

        return categories[choice - 1];
    }

    /*
     * Frågor
     */

    public int askQuestion(Question question) {

        System.out.println();
        System.out.println(question.text());

        for (int i = 0; i < question.options().size(); i++) {
            System.out.println(
                    (i + 1) + ". "
                            + question.options().get(i));
        }

        return inputHandler.getValidInt(
                "Ditt svar: ",
                1,
                4) - 1;
    }

    public void showAnswerResult(boolean correct) {

        if (correct) {
            System.out.println(
                    ConsoleColors.correct("Rätt svar!"));
        } else {
            System.out.println(
                    ConsoleColors.incorrect("Fel svar!"));
        }
    }

    public void showCorrectAnswer(Question question) {
        System.out.println(
                ConsoleColors.incorrect(
                        "Rätt svar var: "
                                + question.getCorrectAnswer()));
    }

    /*
     * Slutresultat
     */

    public void showFinalResult(GameResult result) {

        System.out.println();
        System.out.println("===== RESULTAT =====");

        System.out.println(
                "Spelare: "
                        + result.getPlayer().name());

        System.out.println(
                "Poäng: "
                        + result.getTotalPoints());
        System.out.println(
        "Antal rätt: "
        + result.getCorrectCount()
        + "/10");

        System.out.println(
        "Rätt svar: "
        + result.getCorrectCount()
        + " av 10");

        System.out.println(
                "Tid: "
                        + result.getTotalTimeMs()
                        + " ms");
    }

    /*
     * Meddelanden
     */

    public void informationMessage(String message) {
        System.out.println(
                ConsoleColors.info(message));
    }

    public void invalidInputMessage(String message) {
        System.out.println(
                ConsoleColors.error(message));
    }
}