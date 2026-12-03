import model.Player;
import ui.ConsoleUI;

public class Main {

    public static void main(String[] args) {
        
        ConsoleUI ui = new ConsoleUI();
        
        String playerName = ui.getPlayerName();

        Player player = new Player(playerName);

        System.out.println("Welcome, " + player.name() + "! Let's start the quiz game.");
    }
}