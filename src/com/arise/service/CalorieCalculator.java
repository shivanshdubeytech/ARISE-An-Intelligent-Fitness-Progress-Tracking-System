package com.arise.service;

import com.arise.exception.InvalidInputException;
import com.arise.model.ExerciseType;

/**
 * Calculates calories burned during a workout using MET values.
 */
public class CalorieCalculator {

    private static final double MET_FACTOR = 3.5;
    private static final double MET_DIVISOR = 200.0;

    private CalorieCalculator() {
    }

    /**
     * Calculates calories burned for an exercise session.
     *
     * @param type     exercise category
     * @param minutes  duration in minutes
     * @param weightKg body weight in kilograms
     * @return calories burned in kcal
     */
    public static double calculate(ExerciseType type, int minutes, double weightKg) {
        if (type == null || minutes <= 0 || weightKg <= 0) {
            throw new InvalidInputException("Exercise type, duration, and weight must be valid.");
        }
        double caloriesPerMinute = type.getMet() * MET_FACTOR * weightKg / MET_DIVISOR;
        return caloriesPerMinute * minutes;
    }

    /**
     * Formats calories burned to one decimal place.
     *
     * @param calories calories burned
     * @return formatted calorie string
     */
    public static String format(double calories) {
        return String.format("%.1f kcal", calories);
    }
}
