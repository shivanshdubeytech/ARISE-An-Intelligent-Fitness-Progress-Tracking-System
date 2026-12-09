package com.arise.ui;

import com.arise.exception.InvalidInputException;
import com.arise.model.ExerciseType;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Reads and validates console input from the user.
 */
public class InputValidator {

    private InputValidator() {
    }

    /**
     * Keeps asking until the user enters an integer between {@code min} and {@code max}.
     *
     * @param prompt prompt shown to user
     * @param min    minimum valid integer
     * @param max    maximum valid integer
     * @return valid integer
     */
    public static int readInt(String prompt, int min, int max) {
        while (true) {
            String input = getLine(prompt);
            try {
                int number = Integer.parseInt(input);
                if (number >= min && number <= max) {
                    return number;
                }
                ConsoleUtils.error("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                ConsoleUtils.error("Invalid input. Please enter a whole number.");
            }
        }
    }

    /**
     * Keeps asking until the user enters a decimal number between {@code min} and {@code max}.
     *
     * @param prompt prompt shown to user
     * @param min    minimum valid number
     * @param max    maximum valid number
     * @return valid double
     */
    public static double readDouble(String prompt, double min, double max) {
        while (true) {
            String input = getLine(prompt);
            try {
                double number = Double.parseDouble(input);
                if (number >= min && number <= max) {
                    return number;
                }
                ConsoleUtils.error("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                ConsoleUtils.error("Invalid input. Please enter a valid number.");
            }
        }
    }

    /**
     * Keeps asking until the user enters a non-empty text value.
     *
     * @param prompt prompt shown to user
     * @return non-empty string
     */
    public static String readNonEmpty(String prompt) {
        while (true) {
            String input = getLine(prompt);
            if (!input.isEmpty()) {
                return input;
            }
            ConsoleUtils.error("Input cannot be empty. Please try again.");
        }
    }

    /**
     * Keeps asking until the user enters a valid date (yyyy-MM-dd) or "today" (no future dates).
     *
     * @param prompt prompt shown to user
     * @return valid LocalDate on or before today
     */
    public static LocalDate readDate(String prompt) {
        while (true) {
            String input = getLine(prompt);
            if (input.equalsIgnoreCase("today")) {
                return LocalDate.now();
            }
            try {
                LocalDate date = LocalDate.parse(input);
                if (date.isAfter(LocalDate.now())) {
                    ConsoleUtils.error("Future dates are not allowed.");
                } else {
                    return date;
                }
            } catch (DateTimeParseException e) {
                ConsoleUtils.error("Invalid date. Use yyyy-MM-dd (e.g., 2026-12-09) or 'today'.");
            }
        }
    }

    /**
     * Shows the numbered exercise list and returns the chosen {@link ExerciseType}.
     *
     * @return selected exercise type
     */
    public static ExerciseType readExerciseType() {
        ExerciseType[] types = ExerciseType.values();
        String prompt = "Exercise (1=Running, 2=Weightlifting, 3=Cycling, 4=Yoga, 5=Swimming, 6=Walking): ";
        int choice = readInt(prompt, 1, types.length);
        return types[choice - 1];
    }

    private static String getLine(String prompt) {
        String line = ConsoleUtils.readLine(prompt);
        if (line == null) {
            throw new InvalidInputException("Input stream closed.");
        }
        return line;
    }
}
