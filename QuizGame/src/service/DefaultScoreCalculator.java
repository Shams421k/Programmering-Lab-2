package service;

// Räknar poäng för ett enskilt svar.
public class DefaultScoreCalculator implements ScoreCalculator {

    // Rätt svar ger 5 poäng.
    private static final int RATT_SVAR = 5;

    @Override
    public int calculate(boolean correct, long timeMs) {
        // timeMs finns kvar för att följa interfacet, men tiden ändrar inte poängen.
        if (correct) {
            return RATT_SVAR;
        }

        // Fel svar ger 0 poäng. Det finns inga minuspoäng.
        return 0;
    }
}
