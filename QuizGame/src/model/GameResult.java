package model;

import java.util.ArrayList;
import java.util.List;

public class GameResult {
    private final Player player;
    private final Category category;
    private final List<AnswerResult> answers = new ArrayList<>();

    public GameResult(Player player, Category category) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null");
        }
        this.player = player;
        this.category = category;
    }

    public void addAnswer(AnswerResult answer) {
        answers.add(answer);
    }

    public Player getPlayer() {
        return player;
    }

    public Category getCategory() {
        return category;
    }

    public List<AnswerResult> getAnswers() {
        return List.copyOf(answers);
    }

    public int getTotalPoints() {
        return answers.stream().mapToInt(AnswerResult::points).sum();
    }

    public long getCorrectCount() {
        return answers.stream().filter(AnswerResult::correct).count();
    }

    public long getTotalTimeMs() {
        return answers.stream().mapToLong(AnswerResult::timeMs).sum();
    }
}
