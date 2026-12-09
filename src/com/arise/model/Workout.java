package com.arise.model;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Represents a single completed workout session.
 */
public class Workout {

    /** Column header matching {@link #toString()} table rows. */
    public static final String TABLE_HEADER = String.format(
            "%-12s %-15s %9s %6s %6s %12s", "Date", "Exercise", "Duration", "Sets", "Reps", "Calories"
    );

    private final String id;
    private final LocalDate date;
    private final ExerciseType type;
    private final int durationMinutes;
    private final int sets;
    private final int reps;
    private final double caloriesBurned;

    /**
     * Creates a workout record with an auto-generated ID.
     *
     * @param date            workout date
     * @param type            exercise type
     * @param durationMinutes duration in minutes
     * @param sets            number of sets (0 if N/A)
     * @param reps            number of reps (0 if N/A)
     * @param caloriesBurned  calories burned during this workout
     */
    public Workout(LocalDate date, ExerciseType type, int durationMinutes, int sets, int reps, double caloriesBurned) {
        this.id = UUID.randomUUID().toString();
        this.date = date;
        this.type = type;
        this.durationMinutes = durationMinutes;
        this.sets = sets;
        this.reps = reps;
        this.caloriesBurned = caloriesBurned;
    }

    /**
     * Gets the unique workout ID.
     *
     * @return unique workout ID
     */
    public String getId() {
        return id;
    }

    /**
     * Gets the workout date.
     *
     * @return workout date
     */
    public LocalDate getDate() {
        return date;
    }

    /**
     * Gets the exercise type.
     *
     * @return exercise type
     */
    public ExerciseType getType() {
        return type;
    }

    /**
     * Gets the workout duration in minutes.
     *
     * @return duration in minutes
     */
    public int getDurationMinutes() {
        return durationMinutes;
    }

    /**
     * Gets the number of sets.
     *
     * @return number of sets
     */
    public int getSets() {
        return sets;
    }

    /**
     * Gets the number of reps.
     *
     * @return number of reps
     */
    public int getReps() {
        return reps;
    }

    /**
     * Gets the calories burned during this session.
     *
     * @return calories burned during this session
     */
    public double getCaloriesBurned() {
        return caloriesBurned;
    }

    /**
     * Formats the workout as one aligned table row.
     */
    @Override
    public String toString() {
        String setsText = "-";
        if (sets > 0) {
            setsText = String.valueOf(sets);
        }
        String repsText = "-";
        if (reps > 0) {
            repsText = String.valueOf(reps);
        }
        String caloriesText = String.format("%.1f kcal", caloriesBurned);
        return String.format(
                "%-12s %-15s %9s %6s %6s %12s",
                date, type.getDisplayName(), durationMinutes + " min", setsText, repsText, caloriesText
        );
    }
}
