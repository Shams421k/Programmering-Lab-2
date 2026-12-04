package ui;

import java.util.Scanner; 

public class InputHandler {
   
    private final Scanner scanner;

    public InputHandler(Scanner scanner) {
        this.scanner = scanner; 
    }

    public String getTextInput() {  
        while (true) {
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.print("Tom inmatning. Ange ett giltigt värde: ");
        }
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

}
