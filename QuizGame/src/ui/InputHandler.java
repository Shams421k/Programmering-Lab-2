package ui;

import java.util.Scanner;
// Denna klass ska hantera olika generella inputs och sedan användas i ConsoleUI. 
public class InputHandler {
   
    private final Scanner scanner;
// constuctor ska ha argument Scanner scanner
    public InputHandler() {
       // Constructor ska inte ha System.in detta ska hanteras i main eller annan klass som hanterar flödet och behöver inte vara new scanner this.scanner = scanner.
        scanner = new Scanner(System.in);
    }
// Borde flyttas till ConsoleUI och användas i en metod där
    private Boolean isValidTextInput(String input) {
         // Regex (den sista kollen på raden nedan) kan vara kvar och kollar redan om det är tomt. isEmpty och isBlank är onödiga i detta fall.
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
// Ska vara i issue 4. Kan ta bort denna.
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
// Behöver inte stänga scanner här utan det ska en klass som hanterar flödet göra.
    public void close() {
        scanner.close();
    }
}
