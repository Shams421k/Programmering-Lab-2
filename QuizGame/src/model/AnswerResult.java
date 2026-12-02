package model;

public record AnswerResult(Question question, int chosenIndex, boolean correct, int points, long timeMs) {
    
}