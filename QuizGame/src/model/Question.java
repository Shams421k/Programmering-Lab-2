package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public record Question(String text, List<String> options, int correctIndex, Category category) {
    
    public Question {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Question text cannot be empty");
        }
        if(options == null || options.size() != 4) {
            throw new IllegalArgumentException("A question must have 4 options");
        }
        if (correctIndex < 0 || correctIndex > 3) {
            throw new IllegalArgumentException("Must be index 0-3");
        }
        options = List.copyOf(options);
    }

    public boolean isCorrect(int answerIndex) {
        return answerIndex == correctIndex;
    }

    public String getCorrectAnswer() {
        return options.get(correctIndex);
    }

    public Question withShuffledOptions(Random random) {
        String correctAnswer = getCorrectAnswer();
        List<String> shuffled = new ArrayList<>(options);
        Collections.shuffle(shuffled, random);
        return new Question(text, shuffled, shuffled.indexOf(correctAnswer), category);
    }
}
