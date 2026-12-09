package com.arise.service;

import com.arise.model.ExerciseType;
import com.arise.model.FitnessGoal;
import com.arise.model.User;
import com.arise.model.Workout;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * Builds a multi-line text summary of the user's fitness progress.
 */
public class ProgressReport {

    private static final int MAX_RECENT = 5;
    private static final int MAX_PERCENT = 100;
    private static final String DIVIDER = "-----------------------------------------------------------------";

    private ProgressReport() {
    }

    /**
     * Builds the full progress report string without printing to console.
     *
     * @param user     user profile (can be null)
     * @param workouts workout list
     * @param goal     weekly fitness goal
     * @return formatted report text
     */
    public static String build(User user, List<Workout> workouts, FitnessGoal goal) {
        WorkoutManager manager = new WorkoutManager();
        manager.setAll(workouts);
        FitnessGoal activeGoal = goal;
        if (activeGoal == null) {
            activeGoal = new FitnessGoal();
        }

        StringBuilder sb = new StringBuilder();
        sb.append("================ ARISE PROGRESS SUMMARY ================\n");
        appendProfile(sb, user);
        appendTotals(sb, manager, activeGoal);
        appendRecentWorkouts(sb, manager.getAllSortedNewestFirst());
        appendBreakdown(sb, manager.getBreakdownByType());
        sb.append("========================================================");
        return sb.toString();
    }

    private static void appendProfile(StringBuilder sb, User user) {
        sb.append("\n[Profile & BMI]\n");
        if (user == null) {
            sb.append("Profile : Not registered yet\n");
            sb.append("BMI     : N/A\n");
            return;
        }
        sb.append(user).append("\n");
        double bmi = BMICalculator.calculate(user.getHeightCm(), user.getWeightKg());
        sb.append(BMICalculator.format(bmi)).append("\n");
    }

    private static void appendTotals(StringBuilder sb, WorkoutManager manager, FitnessGoal goal) {
        List<Workout> all = manager.getAll();
        int weekSessions = manager.getSessionCountInWeekOf(LocalDate.now());
        int target = goal.getWeeklySessionTarget();
        int percent = Math.min(MAX_PERCENT, (int) Math.round((weekSessions * 100.0) / target));

        sb.append("\n[Overall Totals & Weekly Goal]\n");
        sb.append("Total Sessions   : ").append(all.size()).append("\n");
        sb.append("Total Duration   : ").append(manager.getTotalDurationMinutes()).append(" min\n");
        sb.append("Total Calories   : ").append(getTotalCaloriesText(all)).append("\n");
        sb.append("Weekly Progress  : ").append(weekSessions).append(" / ")
                .append(target).append(" (").append(percent).append("%)\n");
    }

    private static String getTotalCaloriesText(List<Workout> workouts) {
        double total = 0;
        for (Workout w : workouts) {
            total += w.getCaloriesBurned();
        }
        return CalorieCalculator.format(total);
    }

    private static void appendRecentWorkouts(StringBuilder sb, List<Workout> sorted) {
        sb.append("\n[Last ").append(MAX_RECENT).append(" Workouts]\n");
        if (sorted.isEmpty()) {
            sb.append("No workouts logged yet.\n");
            return;
        }
        sb.append(Workout.TABLE_HEADER).append("\n");
        sb.append(DIVIDER).append("\n");
        int count = Math.min(MAX_RECENT, sorted.size());
        for (int i = 0; i < count; i++) {
            sb.append(sorted.get(i)).append("\n");
        }
    }

    private static void appendBreakdown(StringBuilder sb, Map<ExerciseType, Long> breakdown) {
        sb.append("\n[Breakdown by Exercise Type]\n");
        if (breakdown.isEmpty()) {
            sb.append("No exercise data yet.\n");
            return;
        }
        for (ExerciseType type : ExerciseType.values()) {
            Long count = breakdown.get(type);
            if (count != null) {
                sb.append(String.format("%-16s : %d session(s)%n", type.getDisplayName(), count));
            }
        }
    }
}
