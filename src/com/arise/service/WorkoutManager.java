package com.arise.service;

import com.arise.model.ExerciseType;
import com.arise.model.Workout;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Stores workouts in memory and provides simple summary and counting methods.
 */
public class WorkoutManager {

    private static final int DAYS_TO_SUNDAY = 6;
    private final List<Workout> workouts = new ArrayList<>();

    /**
     * Creates an empty workout manager.
     */
    public WorkoutManager() {
    }

    /**
     * Adds a workout to the list.
     *
     * @param workout workout to add
     */
    public void add(Workout workout) {
        if (workout != null) {
            workouts.add(workout);
        }
    }

    /**
     * Returns a copy of all workouts.
     *
     * @return list of workouts
     */
    public List<Workout> getAll() {
        return new ArrayList<>(workouts);
    }

    /**
     * Returns workouts sorted newest first.
     *
     * @return sorted workout list
     */
    public List<Workout> getAllSortedNewestFirst() {
        return sortNewestFirst(workouts);
    }

    /**
     * Replaces all workouts with the given list.
     *
     * @param list new list of workouts
     */
    public void setAll(List<Workout> list) {
        workouts.clear();
        if (list != null) {
            workouts.addAll(list);
        }
    }

    /**
     * Counts workouts on or after the given date.
     *
     * @param date starting date
     * @return number of workouts
     */
    public int getSessionCountSince(LocalDate date) {
        int count = 0;
        for (Workout w : workouts) {
            if (!w.getDate().isBefore(date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts workouts in the Monday-to-Sunday week containing {@code date}.
     *
     * @param date any date in the target week
     * @return number of workouts in that week
     */
    public int getSessionCountInWeekOf(LocalDate date) {
        int count = 0;
        for (Workout w : workouts) {
            if (isInWeekOf(w.getDate(), date)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates total workout minutes.
     *
     * @return total duration in minutes
     */
    public int getTotalDurationMinutes() {
        int total = 0;
        for (Workout w : workouts) {
            total += w.getDurationMinutes();
        }
        return total;
    }

    /**
     * Counts how many workouts were done for each exercise type.
     *
     * @return map of exercise type to count
     */
    public Map<ExerciseType, Long> getBreakdownByType() {
        Map<ExerciseType, Long> counts = new HashMap<>();
        for (Workout w : workouts) {
            ExerciseType type = w.getType();
            if (counts.containsKey(type)) {
                counts.put(type, counts.get(type) + 1L);
            } else {
                counts.put(type, 1L);
            }
        }
        return counts;
    }

    /**
     * Checks if a date falls inside the Monday-Sunday week of {@code referenceDate}.
     *
     * @param date          date to check
     * @param referenceDate date in the target week
     * @return true if in the same week
     */
    public static boolean isInWeekOf(LocalDate date, LocalDate referenceDate) {
        LocalDate monday = referenceDate.with(DayOfWeek.MONDAY);
        LocalDate sunday = monday.plusDays(DAYS_TO_SUNDAY);
        return !date.isBefore(monday) && !date.isAfter(sunday);
    }

    /**
     * Returns a copy of the workout list sorted newest first.
     *
     * @param source list of workouts
     * @return sorted copy
     */
    public static List<Workout> sortNewestFirst(List<Workout> source) {
        List<Workout> copy = new ArrayList<>();
        if (source == null) {
            return copy;
        }
        for (int i = source.size() - 1; i >= 0; i--) {
            copy.add(source.get(i));
        }
        for (int i = 0; i < copy.size() - 1; i++) {
            for (int j = i + 1; j < copy.size(); j++) {
                if (copy.get(j).getDate().isAfter(copy.get(i).getDate())) {
                    Workout temp = copy.get(i);
                    copy.set(i, copy.get(j));
                    copy.set(j, temp);
                }
            }
        }
        return copy;
    }
}
