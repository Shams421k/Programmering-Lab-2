package model;

public record Player(String name) {
    
    public Player {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        name = name.trim();
    }
}