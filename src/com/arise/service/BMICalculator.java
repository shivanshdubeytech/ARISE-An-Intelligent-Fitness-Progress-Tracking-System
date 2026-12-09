package com.arise.service;

import com.arise.exception.InvalidInputException;

/**
 * Calculates Body Mass Index (BMI) and WHO weight categories.
 */
public class BMICalculator {

    private static final double CM_PER_METER = 100.0;
    private static final double UNDERWEIGHT_LIMIT = 18.5;
    private static final double NORMAL_LIMIT = 25.0;
    private static final double OVERWEIGHT_LIMIT = 30.0;

    private BMICalculator() {
    }

    /**
     * Calculates BMI using weight / (height in meters)^2.
     *
     * @param heightCm height in centimeters
     * @param weightKg weight in kilograms
     * @return calculated BMI value
     */
    public static double calculate(double heightCm, double weightKg) {
        if (heightCm <= 0 || weightKg <= 0) {
            throw new InvalidInputException("Height and weight must be greater than zero.");
        }
        double heightMeters = heightCm / CM_PER_METER;
        return weightKg / (heightMeters * heightMeters);
    }

    /**
     * Returns the WHO category for a BMI value.
     *
     * @param bmi calculated BMI
     * @return Underweight, Normal, Overweight, or Obese
     */
    public static String categorize(double bmi) {
        if (bmi < UNDERWEIGHT_LIMIT) {
            return "Underweight";
        } else if (bmi < NORMAL_LIMIT) {
            return "Normal";
        } else if (bmi < OVERWEIGHT_LIMIT) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    /**
     * Formats BMI to one decimal place along with its category.
     *
     * @param bmi calculated BMI
     * @return formatted string such as "BMI: 22.9 (Normal)"
     */
    public static String format(double bmi) {
        return String.format("BMI: %.1f (%s)", bmi, categorize(bmi));
    }
}
