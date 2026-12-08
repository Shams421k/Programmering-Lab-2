import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import model.AnswerResult;
import model.Category;
import model.GameResult;
import model.Player;
import model.Question;
import repository.CsvQuestionRepository;
import repository.QuestionRepository;
import service.DefaultScoreCalculator;
import service.GameService;
import ui.ConsoleUI;
import ui.InputHandler;

public class Main {

    public static void main(String[] args) {
         try (Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)) {

            ConsoleUI ui = new ConsoleUI(new InputHandler(scanner));

            try {
                QuestionRepository repository =
                        new CsvQuestionRepository(findCsvFile());

                GameService gameService =
                        new GameService(repository, new DefaultScoreCalculator(), new Random());

                start(ui, gameService);

            } catch (IllegalArgumentException | IllegalStateException e) {
                ui.invalidInputMessage("Spelet kunde inte startas: " + e.getMessage());
            }
        }
    }

    private static Path findCsvFile() {
        Path fromQuizGame = Path.of("data", "questions.csv");
        if (Files.exists(fromQuizGame)) {
            return fromQuizGame;
        }
        return Path.of("QuizGame", "data", "questions.csv");
    }
     private static void start(ConsoleUI ui, GameService gameService) {
        Player player = new Player(ui.getPlayerName());
        ui.informationMessage("Välkommen " + player.name() + "!");

        while (true) {
            Category category = ui.chooseCategory();

            List<Question> questions = gameService.getRandomQuestions(category);
            GameResult result = gameService.createGameResult(player, category);

            for (int i = 0; i < questions.size(); i++) {
                Question question = questions.get(i);
                
                System.out.println();  
                ui.informationMessage("Fråga " + (i + 1) + " av " + questions.size());

                long startTime = System.nanoTime();
                int chosenIndex = ui.askQuestion(question);
                long timeMs = (System.nanoTime() - startTime) / 1_000_000;

                AnswerResult answer =
                        gameService.submitAnswer(result, question, chosenIndex, timeMs);

                ui.showAnswerResult(answer.correct());
                if (!answer.correct()) {
                    ui.showCorrectAnswer(question);
                }
            }

            ui.showFinalResult(result);
            ui.showFinalResult(result);

            if (!ui.askPlayAgain()) {
                ui.informationMessage(
               "Tack för att du spelade! Hej då!");
             break;
          }
        }
    }
}

