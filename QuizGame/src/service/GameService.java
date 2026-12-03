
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

public class GameService {

    private static final int QUESTIONS_PER_ROUND = 10;

    private final QuestionRepository questionRepository;
    private final ScoreCalculator scoreCalculator;

    public GameService(QuestionRepository questionRepository,
        ScoreCalculator scoreCalculator) {
        this.questionRepository = questionRepository;
        this.scoreCalculator = scoreCalculator;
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

        Collections.shuffle(shuffledQuestions);

        return List.copyOf(
                shuffledQuestions.subList(0, QUESTIONS_PER_ROUND)
        );
    }

    public GameResult createGameResult(Player player, Category category) {
        return new GameResult(player, category);
    }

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
    }
}
