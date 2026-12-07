
package ui;
import model.Category;

public class ConsoleUI {

    private final InputHandler inputHandler;

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLACK = "\u001B[30m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_WHITE = "\u001B[37m";

    public ConsoleUI(InputHandler inputHandler) {
        this.inputHandler = inputHandler;
    }

    private boolean isValidTextInput(String input) {
        return input.matches("[a-zA-ZåäöÅÄÖ0-9]+");
    }

    public String getPlayerName() {
        while (true) {
            System.out.print("Ange ditt namn: ");
            String name = inputHandler.getTextInput();

            if (!name.isEmpty() && isValidTextInput(name)) {
                return name;
            }

            invalidInputMessage(
                    "Ogiltigt namn. Vänligen ange ett giltigt namn.");
        }
    }

    public int categoriesToPlay() {
        while (true) {
            int choice = inputHandler.getValidInt(
                    "Vill du spela en kategori eller alla? Skriv 1 (en) eller 5 (alla): ",
                    1,
                    5);

            if (choice == 1 || choice == 5) {
                return choice;
            }

            invalidInputMessage(
                    "Ogiltigt val. Vänligen ange 1 (en kategori) eller 5 (alla kategorier).");
        }
    }

    public int selectCategory() {
        return inputHandler.getValidInt(
                "Välj en kategori: 1. Historia, 2. Geografi, 3. Sport, 4. Vetenskap, 5. Allmänbildning: ",
                1,
                5);
    }

/*         public Category chooseCategory() {
        Category[] categories = Category.values();
        int allOption = categories.length + 1;

        System.out.println();
        System.out.println("Välj kategori:");
        for (int i = 0; i < categories.length; i++) {
            System.out.println("  " + (i + 1) + ". " + categories[i].getDisplayName());
        }
        System.out.println("  " + allOption + ". Alla kategorier");

        int choice = inputHandler.getValidInt("Ditt val: ", 1, allOption);

        if (choice == allOption) {
            return null;
        }
        return categories[choice - 1];
    } */

    public void informationMessage(String message) {
        System.out.println(ANSI_BLUE + message + ANSI_RESET);
    }

    public void invalidInputMessage(String message) {
        System.out.println(ANSI_RED + message + ANSI_RESET);
    }
}
