package ui;

import java.util.Scanner; 

public class ConsoleUI {
    
    private Scanner scanner;

    public ConsoleUI() {
        scanner = new Scanner(System.in);
    }

    public String getPlayerName() {
        System.out.print("Enter your name: ");
        return scanner.nextLine();
    }
}   
