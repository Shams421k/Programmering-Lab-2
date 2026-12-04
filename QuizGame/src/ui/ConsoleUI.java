package ui;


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
        System.out.print("Ange ditt namn: ");
        String name = inputHandler.getTextInput();       
        while (true) {
            if (isValidTextInput(name)) {
                break;
            } else {
                System.out.print("Ogiltigt namn. Vänligen ange ett giltigt namn: ");
                name = inputHandler.getTextInput();
            }
        }
        return name;
    }

      public int categoriesToPlay() {
        System.out.print("Vill du spela en kategori eller alla? Skriv 1 (en) eller 5 (alla): ");
        return inputHandler.getIntInput();
    }

    public int selectCategory() {
        System.out.print("Välj en kategori: 1. Historia, 2. Geografi, 3. Sport, 4. Vetenskap 5. Allmänbildning: ");
        return inputHandler.getIntInput();
    }

    public void informationMessage(String message) {
          System.out.println(ANSI_BLUE + message + ANSI_RESET);
    }

    public void invalidInputMessage(String message) {
        System.out.println(ANSI_RED + message + ANSI_RESET);
    }

}   
