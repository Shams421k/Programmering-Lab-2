import model.Player;
import ui.ConsoleUI;

public class Main {

    public static void main(String[] args) {
        
        ConsoleUI ui = new ConsoleUI();
        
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