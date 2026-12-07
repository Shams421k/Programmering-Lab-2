
package ui;

import java.util.Scanner;

public class InputHandler {

    private final Scanner scanner;

    public InputHandler(Scanner scanner) {
        this.scanner = scanner;
    }

    // Reads text input
    public String getTextInput() {
        return scanner.nextLine().trim();
    }

    // Reads and validates numeric input
    public int getValidInt(String message, int min, int max) {

        while (true) {
            System.out.print(ConsoleColors.cyan(message));
            String input = scanner.nextLine().trim();

            try {
                int number = Integer.parseInt(input);

                if (number >= min && number <= max) {
                    return number;
                }

            } catch (NumberFormatException e) {
                // Invalid input
            }

            System.out.println(ConsoleColors.red(
                    "Ogiltig inmatning. Ange ett heltal mellan "
                            + min + " och " + max + "."));
        }
    }
}
