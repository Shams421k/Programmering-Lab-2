package ui;

import java.util.Scanner;

public class InputHandler {
   
    private final Scanner scanner;

    public InputHandler() {
        scanner = new Scanner(System.in);
    }

    private Boolean isValidTextInput(String input) {
         // inte tomt eller blankt eller whitespace eller specialtecken
        return !input.isEmpty() && !input.isBlank() && input.matches("[a-zA-ZåäöÅÄÖ0-9]+");
    }

    public String getTextInput() {
        String input = scanner.nextLine().trim();
       
        while (!isValidTextInput(input)) {
            System.out.print("Input kan inte vara tomt, innehålla blanksteg eller specialtecken. Vänligen ange ett giltigt värde: ");
            input = scanner.nextLine().trim();
        }
        return input;
    }

    public int getIntInput() {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Ogiltig inmatning. Vänligen ange ett heltal: ");
            }
        }
    }

    public void close() {
        scanner.close();
    }
}
