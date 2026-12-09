package com.arise.model;

/**
 * Supported exercise categories paired with their Metabolic Equivalent of Task (MET) values.
 *
 * @version 1.0.0
 */
public enum ExerciseType {

    /** High-intensity running (MET 9.8). */
    RUNNING(9.8, "Running"),

    /** Strength / resistance weightlifting (MET 6.0). */
    WEIGHTLIFTING(6.0, "Weightlifting"),

    /** Moderate-to-vigorous cycling (MET 7.5). */
    CYCLING(7.5, "Cycling"),

    /** Low-impact yoga practice (MET 2.5). */
    YOGA(2.5, "Yoga"),

    /** Lap swimming (MET 8.0). */
    SWIMMING(8.0, "Swimming"),

    /** Brisk walking (MET 3.5). */
    WALKING(3.5, "Walking");

    private final double met;
    private final String displayName;

    ExerciseType(double met, String displayName) {
        this.met = met;
        this.displayName = displayName;
    }

    /**
     * Returns the MET intensity factor for this exercise type.
     *
     * @return MET value used in calorie estimation
     */
    public double getMet() {
        return met;
    }

    /**
     * Returns the human-readable Title Case name of this exercise type.
     *
     * @return formatted display name
     */
    public String getDisplayName() {
        return displayName;
    }
}
