package com.arise.ui;

import java.util.Scanner;

/**
 * Provides ANSI console colors, simple print helpers, and a single shared Scanner.
 */
public class ConsoleUtils {

    /** Resets console text color. */
    public static final String RESET = "\u001B[0m";

    /** Green color for success messages. */
    public static final String GREEN = "\u001B[32m";

    /** Red color for error messages. */
    public static final String RED = "\u001B[31m";

    /** Yellow color for warning messages. */
    public static final String YELLOW = "\u001B[33m";

    /** Cyan color for headers and info text. */
    public static final String CYAN = "\u001B[36m";

    /** Bold text style. */
    public static final String BOLD = "\u001B[1m";

    private static final String DIVIDER = "-----------------------------------------------------------------";
    private static final Scanner SCANNER = new Scanner(System.in);

    private ConsoleUtils() {
    }

    /**
     * Prints the main title banner.
     *
     * @param title banner text
     */
    public static void printHeader(String title) {
        System.out.println(CYAN + BOLD + "========== " + title + " ==========" + RESET);
    }

    /**
     * Prints a section title.
     *
     * @param title section heading
     */
    public static void printSubHeader(String title) {
        System.out.println();
        System.out.println(CYAN + BOLD + "--- " + title + " ---" + RESET);
    }

    /**
     * Prints a green success message.
     *
     * @param msg message text
     */
    public static void success(String msg) {
        System.out.println(GREEN + "✓ " + msg + RESET);
    }

    /**
     * Prints a red error message.
     *
     * @param msg error text
     */
    public static void error(String msg) {
        System.out.println(RED + "✗ " + msg + RESET);
    }

    /**
     * Prints a yellow warning message.
     *
     * @param msg warning text
     */
    public static void warning(String msg) {
        System.out.println(YELLOW + "! " + msg + RESET);
    }

    /**
     * Prints a cyan info message.
     *
     * @param msg info text
     */
    public static void info(String msg) {
        System.out.println(CYAN + msg + RESET);
    }

    /**
     * Prints a horizontal divider line.
     */
    public static void printDivider() {
        System.out.println(DIVIDER);
    }

    /**
     * Shows a prompt and reads one trimmed line from the user.
     *
     * @param prompt prompt text
     * @return trimmed line, or null if input ended
     */
    public static String readLine(String prompt) {
        System.out.print(prompt);
        if (!SCANNER.hasNextLine()) {
            return null;
        }
        return SCANNER.nextLine().trim();
    }
}
