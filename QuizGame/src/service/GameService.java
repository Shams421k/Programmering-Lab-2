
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
import java.util.Random;

public class GameService {

    private static final int QUESTIONS_PER_ROUND = 10;
    private static final int QUESTIONS_PER_CATEGORY = 2;

    private final QuestionRepository questionRepository;
    private final ScoreCalculator scoreCalculator;
    private final Random random;

    public GameService(QuestionRepository questionRepository,
                       ScoreCalculator scoreCalculator,
                       Random random) {

        this.questionRepository = questionRepository;
        this.scoreCalculator = scoreCalculator;
        this.random = random;
    }

    public List<Question> getRandomQuestions(Category category) {

        List<Question> selectedQuestions = new ArrayList<>();

        if (category == null) {

            for (Category currentCategory : Category.values()) {

                List<Question> categoryQuestions =
                        new ArrayList<>(
                                questionRepository.getByCategory(currentCategory)
                        );

                if (categoryQuestions.size() < QUESTIONS_PER_CATEGORY) {
                    throw new IllegalStateException(
                            "Not enough questions in category: "
                                    + currentCategory.getDisplayName()
                    );
                }

                Collections.shuffle(categoryQuestions, random);

                selectedQuestions.addAll(
                        categoryQuestions.subList(0, QUESTIONS_PER_CATEGORY)
                );
            }

        } else {

            List<Question> categoryQuestions =
                    new ArrayList<>(
                            questionRepository.getByCategory(category)
                    );

            if (categoryQuestions.size() < QUESTIONS_PER_ROUND) {
                throw new IllegalStateException(
                        "Not enough questions in category: "
                                + category.getDisplayName()
                );
            }

            Collections.shuffle(categoryQuestions, random);

            selectedQuestions.addAll(
                    categoryQuestions.subList(0, QUESTIONS_PER_ROUND)
            );
        }

        Collections.shuffle(selectedQuestions, random);

        return selectedQuestions.stream()
                .map(question -> question.withShuffledOptions(random))
                .toList();
    }

    public GameResult createGameResult(Player player, Category category) {
        return new GameResult(player, category);
    }

    public AnswerResult submitAnswer(GameResult gameResult,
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

        return answerResult;
    }
}
