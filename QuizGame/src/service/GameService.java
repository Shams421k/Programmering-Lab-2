
package service;

import model.AnswerResult;
import model.Category;
import model.GameResult;
import model.Player;
import model.Question;
import repository.QuestionRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
// import java.util.Random;

public class GameService {

    private static final int QUESTIONS_PER_ROUND = 10;

    private final QuestionRepository questionRepository;
    private final ScoreCalculator scoreCalculator;
    // private final Random random;

    public GameService(QuestionRepository questionRepository,
        ScoreCalculator scoreCalculator /*, Random random */) {
        this.questionRepository = questionRepository;
        this.scoreCalculator = scoreCalculator;
        // this.random = random;
    }

    public List<Question> getRandomQuestions(Category category) {

        List<Question> questions;

        if (category == null) {
            questions = questionRepository.getAll();
        } else {
            questions = questionRepository.getByCategory(category);
        }

        if (questions.size() < QUESTIONS_PER_ROUND) {
            throw new IllegalStateException(
                    "Not enough questions available for this round"
            );
        }

        List<Question> shuffledQuestions = new ArrayList<>(questions);

        Collections.shuffle(shuffledQuestions /*, random */);

        return List.copyOf(
                shuffledQuestions.subList(0, QUESTIONS_PER_ROUND));
        // return shuffledQuestions.subList(0, QUESTIONS_PER_ROUND).stream()
        //         .map(question -> question.withShuffledOptions(random))
        //         .toList();
    }

    public GameResult createGameResult(Player player, Category category) {
        return new GameResult(player, category);
    }
// void till AnswerResult
    public void submitAnswer(GameResult gameResult,
                             Question question,
                             int chosenIndex,
                             long timeMs) {

        boolean correct = question.isCorrect(chosenIndex);

        int points = scoreCalculator.calculate(correct, timeMs);

        AnswerResult answerResult = new AnswerResult(
                question,
                chosenIndex,
                correct,
                points,
                timeMs
        );

        gameResult.addAnswer(answerResult);
        // return answerResult;
    }
}
