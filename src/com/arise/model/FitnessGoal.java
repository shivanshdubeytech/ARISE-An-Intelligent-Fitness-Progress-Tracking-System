package com.arise.model;

/**
 * Stores the user's weekly workout target.
 */
public class FitnessGoal {

    /** Default weekly target (3 sessions). */
    public static final int DEFAULT_TARGET = 3;

    /** Minimum allowed weekly target. */
    public static final int MIN_TARGET = 1;

    /** Maximum allowed weekly target. */
    public static final int MAX_TARGET = 14;

    private int weeklySessionTarget;

    /**
     * Creates a goal with the default target of 3 sessions per week.
     */
    public FitnessGoal() {
        this.weeklySessionTarget = DEFAULT_TARGET;
    }

    /**
     * Creates a goal with a custom weekly target.
     *
     * @param weeklySessionTarget target sessions per week
     */
    public FitnessGoal(int weeklySessionTarget) {
        this.weeklySessionTarget = weeklySessionTarget;
    }

    /**
     * Gets the weekly session target.
     *
     * @return weekly session target
     */
    public int getWeeklySessionTarget() {
        return weeklySessionTarget;
    }

    /**
     * Updates the weekly session target.
     *
     * @param weeklySessionTarget new weekly session target
     */
    public void setWeeklySessionTarget(int weeklySessionTarget) {
        this.weeklySessionTarget = weeklySessionTarget;
    }

    /**
     * Returns a readable description of the weekly goal.
     */
    @Override
    public String toString() {
        return "Weekly Goal: " + weeklySessionTarget + " session(s)/week";
    }
}
