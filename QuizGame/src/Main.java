import java.util.Scanner;
import model.Player;
import ui.ConsoleUI;
import ui.InputHandler;   

public class Main {

    public static void main(String[] args) {
        InputHandler inputHandler = new InputHandler(new Scanner(System.in));
        ConsoleUI ui = new ConsoleUI(inputHandler);
        
        String playerName = ui.getPlayerName();

        Player player = new Player(playerName);

        ui.informationMessage("Välkommen " + player.name() + "!");
        ui.informationMessage("Låt oss starta quizspelet.");

        int amountOfCategories = ui.categoriesToPlay();
        while (amountOfCategories != 1 && amountOfCategories != 5) {
            ui.invalidInputMessage("Ogiltigt val. Vänligen ange 1 (en kategori) eller 5 (alla kategorier).");
            amountOfCategories = ui.categoriesToPlay();
        }

        ui.informationMessage("Du har valt att spela: " + amountOfCategories + " kategorier.");
    }
}