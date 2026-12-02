package model;

// Quizets fem kategorier. Visningsnamnet ska matcha CSV-filen.
public enum Category {
    GEOGRAFI("Geografi"),
    HISTORIA("Historia"),
    SPORT("Sport"),
    VETENSKAP("Vetenskap"),
    ALLMANBILDNING("Allmänbildning");

    private final String displayName;

    Category(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
