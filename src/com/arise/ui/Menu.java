package com.arise.ui;

import com.arise.exception.InvalidInputException;
import com.arise.model.ExerciseType;
import com.arise.model.FitnessGoal;
import com.arise.model.User;
import com.arise.model.Workout;
import com.arise.service.BMICalculator;
import com.arise.service.CalorieCalculator;
import com.arise.service.ProgressReport;
import com.arise.service.WorkoutManager;
import java.time.LocalDate;
import java.util.List;

/**
 * Displays the console menu and handles user choices.
 */
public class Menu {

    private static final int MIN_AGE = 5;
    private static final int MAX_AGE = 120;
    private static final double MIN_HEIGHT_CM = 50.0;
    private static final double MAX_HEIGHT_CM = 250.0;
    private static final double MIN_WEIGHT_KG = 20.0;
    private static final double MAX_WEIGHT_KG = 300.0;
    private static final int MIN_DURATION = 1;
    private static final int MAX_DURATION = 300;
    private static final int MAX_SETS = 100;
    private static final int MAX_REPS = 1000;
    private static final int PAGE_SIZE = 20;

    private User user;
    private final WorkoutManager workoutManager;
    private final FitnessGoal goal;
    private boolean running;

    /**
     * Creates a new Menu with empty workout history and default weekly goal.
     */
    public Menu() {
        this.workoutManager = new WorkoutManager();
        this.goal = new FitnessGoal();
    }

    /**
     * Starts the main menu loop until the user chooses Exit.
     */
    public void start() {
        ConsoleUtils.warning("No user profile registered yet. Select Option 1 to register.");
        running = true;

        while (running) {
            printMenu();
            readAndRunChoice();
        }
    }

    private void printMenu() {
        System.out.println();
        ConsoleUtils.printHeader("ARISE");
        ConsoleUtils.info("Personal Fitness and Workout Tracking System");
        System.out.println();
        System.out.println("1. Register / Update Profile");
        System.out.println("2. View Profile");
        System.out.println("3. Add Workout");
        System.out.println("4. View Workout History");
        System.out.println("5. Calculate BMI");
        System.out.println("6. Set Weekly Fitness Goal");
        System.out.println("7. View Progress Summary");
        System.out.println("0. Exit");
        System.out.println();
    }

    private void readAndRunChoice() {
        try {
            String raw = ConsoleUtils.readLine("Enter your choice: ");
            if (raw == null) {
                running = false;
                return;
            }
            int choice = Integer.parseInt(raw);
            handleChoice(choice);
        } catch (NumberFormatException e) {
            ConsoleUtils.error("Invalid choice. Please enter a number from 0 to 7.");
        } catch (InvalidInputException e) {
            ConsoleUtils.warning("Input closed. Exiting...");
            running = false;
        } catch (Exception e) {
            ConsoleUtils.error("Something went wrong: " + e.getMessage());
        }
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 1:
                registerOrUpdateProfile();
                break;
            case 2:
                viewProfile();
                break;
            case 3:
                addWorkout();
                break;
            case 4:
                viewHistory();
                break;
            case 5:
                calculateBmi();
                break;
            case 6:
                setGoal();
                break;
            case 7:
                viewProgress();
                break;
            case 0:
                ConsoleUtils.info("Thank you for using ARISE. Stay consistent!");
                running = false;
                break;
            default:
                ConsoleUtils.error("Invalid choice. Please enter a number from 0 to 7.");
                break;
        }
    }

    private void registerOrUpdateProfile() {
        ConsoleUtils.printSubHeader("Register / Update Profile");
        if (user != null) {
            ConsoleUtils.info("Current profile: " + user.getName() + ", Age " + user.getAge()
                    + ", " + user.getHeightCm() + " cm, " + user.getWeightKg() + " kg");
        }
        String name = InputValidator.readNonEmpty("Name: ");
        int age = InputValidator.readInt("Age (5-120): ", MIN_AGE, MAX_AGE);
        double heightCm = InputValidator.readDouble("Height in cm (50-250): ", MIN_HEIGHT_CM, MAX_HEIGHT_CM);
        double weightKg = InputValidator.readDouble("Weight in kg (20-300): ", MIN_WEIGHT_KG, MAX_WEIGHT_KG);

        if (user == null) {
            user = new User(name, age, heightCm, weightKg);
            ConsoleUtils.success("Profile registered for " + name + ".");
        } else {
            user.setName(name);
            user.setAge(age);
            user.setHeightCm(heightCm);
            user.setWeightKg(weightKg);
            ConsoleUtils.success("Profile updated for " + name + ".");
        }
    }

    private void viewProfile() {
        if (user == null) {
            ConsoleUtils.warning("No profile registered yet. Choose Option 1 first.");
            return;
        }
        ConsoleUtils.printSubHeader("User Profile");
        System.out.println(user);
        double bmi = BMICalculator.calculate(user.getHeightCm(), user.getWeightKg());
        System.out.println(BMICalculator.format(bmi));
        System.out.println(goal);
    }

    private void addWorkout() {
        if (user == null) {
            ConsoleUtils.error("Please register your profile first (Option 1).");
            return;
        }
        ConsoleUtils.printSubHeader("Add Workout");
        ExerciseType type = InputValidator.readExerciseType();
        LocalDate date = InputValidator.readDate("Date (yyyy-MM-dd or 'today'): ");
        int duration = InputValidator.readInt("Duration (minutes, 1-300): ", MIN_DURATION, MAX_DURATION);
        int sets = InputValidator.readInt("Sets (0 if N/A): ", 0, MAX_SETS);
        int reps = InputValidator.readInt("Reps (0 if N/A): ", 0, MAX_REPS);

        double caloriesBurned = CalorieCalculator.calculate(type, duration, user.getWeightKg());
        Workout workout = new Workout(date, type, duration, sets, reps, caloriesBurned);
        workoutManager.add(workout);
        ConsoleUtils.success("Workout added: " + type.getDisplayName() + ", " + duration + " min, " + date);
        ConsoleUtils.success("Calories burned: " + CalorieCalculator.format(caloriesBurned));
    }

    private void viewHistory() {
        ConsoleUtils.printSubHeader("Workout History");
        List<Workout> list = workoutManager.getAllSortedNewestFirst();
        if (list.isEmpty()) {
            ConsoleUtils.warning("No workouts logged yet.");
            return;
        }
        for (int start = 0; start < list.size(); start += PAGE_SIZE) {
            int end = Math.min(start + PAGE_SIZE, list.size());
            System.out.println(Workout.TABLE_HEADER);
            ConsoleUtils.printDivider();
            for (int i = start; i < end; i++) {
                System.out.println(list.get(i));
            }
            ConsoleUtils.info("Showing " + (start + 1) + "-" + end + " of " + list.size() + " workout(s).");
            if (end < list.size()) {
                String next = ConsoleUtils.readLine("Press Enter for next page, or 'q' to stop: ");
                if (next == null || next.equalsIgnoreCase("q")) {
                    return;
                }
            }
        }
    }

    private void calculateBmi() {
        if (user == null) {
            ConsoleUtils.error("Please register your profile first (Option 1).");
            return;
        }
        ConsoleUtils.printSubHeader("BMI Calculator");
        double bmi = BMICalculator.calculate(user.getHeightCm(), user.getWeightKg());
        String result = BMICalculator.format(bmi);
        if (BMICalculator.categorize(bmi).equals("Normal")) {
            ConsoleUtils.success(result);
        } else {
            ConsoleUtils.warning(result);
        }
    }

    private void setGoal() {
        ConsoleUtils.printSubHeader("Set Weekly Fitness Goal");
        ConsoleUtils.info("Current " + goal);
        int target = InputValidator.readInt(
                "Weekly sessions target (1-14): ",
                FitnessGoal.MIN_TARGET,
                FitnessGoal.MAX_TARGET
        );
        goal.setWeeklySessionTarget(target);
        ConsoleUtils.success("Weekly goal updated to " + target + " session(s)/week.");
    }

    private void viewProgress() {
        System.out.println();
        System.out.println(ProgressReport.build(user, workoutManager.getAll(), goal));
    }
}
