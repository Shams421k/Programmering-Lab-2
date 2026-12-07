package ui;

public final class ConsoleColors {

    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String BLUE = "\u001B[34m";
    private static final String CYAN = "\u001B[36m";

    private ConsoleColors() {
    }

    public static String error(String text) {
        return RED + text + RESET;
    }

    public static String correct(String text) {
        return GREEN + text + RESET;
    }

    public static String incorrect(String text) {
        return RED + text + RESET;
    }

    public static String prompt(String text) {
        return CYAN + text + RESET;
    }

    public static String info(String text) {
        return BLUE + text + RESET;
    }
}