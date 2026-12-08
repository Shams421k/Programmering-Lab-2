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
            System.out.print(ConsoleColors.cyan("Ange ditt namn: "));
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
        System.out.println(ConsoleColors.blue("Välj kategori:"));

        for (int i = 0; i < categories.length; i++) {
            System.out.println(ConsoleColors.yellow(
                    (i + 1) + ". "
                    + categories[i].getDisplayName()));
        }

        System.out.println(ConsoleColors.yellow(
                allOption + ". Alla kategorier"));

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
        System.out.println(ConsoleColors.blue(ConsoleColors.blue(question.text())));

        for (int i = 0; i < question.options().size(); i++) {
            System.out.println(ConsoleColors.cyan(
                    (i + 1) + ". "
                            + question.options().get(i)));
        }

        return inputHandler.getValidInt(
                "Ditt svar: ",
                1,
                4) - 1;
    }

    public void showAnswerResult(boolean correct) {

        if (correct) {
            System.out.println(
                    ConsoleColors.green("Rätt svar!"));
        } else {
            System.out.println(
                    ConsoleColors.red("Fel svar!"));
        }
    }

    public void showCorrectAnswer(Question question) {
        System.out.println(
                ConsoleColors.yellow(
                        "Rätt svar var: "
                                + question.getCorrectAnswer()));
    }

    /*
     * Slutresultat
     */

    public void showFinalResult(GameResult result) {

        System.out.println();
        System.out.println(ConsoleColors.cyan("===== RESULTAT ====="));

        System.out.println(ConsoleColors.orange(
                "Spelare: "
                        + result.getPlayer().name()));

        System.out.println(ConsoleColors.orange(
                "Poäng: "
                        + result.getTotalPoints()));
        System.out.println(ConsoleColors.orange(
        "Antal rätt: "
        + result.getCorrectCount()
        + "/10"));

        System.out.println(ConsoleColors.orange(
        "Rätt svar: "
        + result.getCorrectCount()
        + " av 10"));

        long totalSeconds = result.getTotalTimeMs() / 1000;
        long minutes = totalSeconds / 60;
        long seconds = totalSeconds % 60;

        System.out.println(ConsoleColors.orange(
                "Tid: " + minutes + " min " + seconds + " sek"));
    }
    public boolean askPlayAgain() {

         System.out.println();
         System.out.println(ConsoleColors.blue(
            "Vill du spela igen?"));
         System.out.println(ConsoleColors.yellow(
            "1. Ja, spela igen"));
         System.out.println(ConsoleColors.yellow(
            "2. Nej, avsluta spelet"));

          int choice = inputHandler.getValidInt(
            "Ditt val: ",
            1,
            2);

        return choice == 1;
   }

    /*
     * Meddelanden
     */

    public void informationMessage(String message) {
        System.out.println(
                ConsoleColors.blue(message));
    }

    public void invalidInputMessage(String message) {
        System.out.println(
                ConsoleColors.red(message));
    }
}