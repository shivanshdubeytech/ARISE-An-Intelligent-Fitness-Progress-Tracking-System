# ARISE:- Personal Fitness and Workout Tracking System

A clean, layered, console-based Core Java (JDK 17+) application for tracking personal fitness profiles, workout sessions, BMI, calorie expenditure, and weekly fitness goals in memory.

---

## Features

- **User Profile Management:** Register or update name, age, height (cm), and weight (kg). When updating, press `Enter` to keep existing values.
- **Workout Logging with Calories Burned:** Record workouts across 6 exercise types (`Running`, `Weightlifting`, `Cycling`, `Yoga`, `Swimming`, `Walking`) with date (`yyyy-MM-dd` or `today`), duration, sets, and reps—and immediately see how many calories you burned during the activity using MET values.
- **Paged Workout History:** View workouts in an aligned table (including calories burned) sorted newest first, paginated at 20 rows per page (`Enter` for next page, `q` to stop).
- **BMI Calculator:** Computes Body Mass Index and categorizes it using World Health Organization (WHO) thresholds (`Underweight`, `Normal`, `Overweight`, `Obese`).
- **Weekly Fitness Goal & Progress Summary:** Tracks sessions completed during the current Monday–Sunday ISO week against a configurable weekly target (`1-14`), displaying totals, recent workouts, and exercise breakdown.
- **Crash-Proof Console UI:** ANSI color-coded terminal output with strict input validation loops (`InputValidator`) and custom validation errors (`InvalidInputException`).

---

## How to Run

### 1. From the Terminal (macOS / Linux)

```bash
# Compile
mkdir -p bin
javac -d bin $(find src -name "*.java")

# Run
java -cp bin com.arise.Main
```

### 2. From Windows PowerShell

```powershell
mkdir bin -Force
javac -d bin (Get-ChildItem -Recurse src -Filter *.java | ForEach-Object FullName)
java -cp bin com.arise.Main
```

### 3. In Eclipse

1. Open **File -> New -> Java Project** (point to the `ARISE` folder with `src` as the source folder).
2. Ensure JDK 17+ is selected in Project Properties -> Java Build Path.
3. Open `src/com/arise/Main.java` and click **Run**.

---

## Generating Javadoc

```bash
javadoc -d docs -sourcepath src -subpackages com.arise
```

---

## Sample Console Output

```text
========== ARISE ==========
Personal Fitness and Workout Tracking System

1. Register / Update Profile
2. View Profile
3. Add Workout
4. View Workout History
5. Calculate BMI
6. Set Weekly Fitness Goal
7. View Progress Summary
0. Exit

Enter your choice: 3

--- Add Workout ---
Exercise (1=Running, 2=Weightlifting, 3=Cycling, 4=Yoga, 5=Swimming, 6=Walking): 1
Date (yyyy-MM-dd or 'today'): today
Duration (minutes, 1-300): 45
Sets (0 if N/A): 0
Reps (0 if N/A): 0
✓ Workout added: Running, 45 min, 2026-12-09
✓ Calories burned: 540.2 kcal
```

---

## Architecture & Class Diagram (ASCII)

ARISE follows a clean **3-layer in-memory architecture**: `UI -> Service -> Model`.

```text
                        +------------------------+
                        |      com.arise.Main    |
                        |  (entry point only)    |
                        +-----------+------------+
                                    |
                                    v
+-----------------------------------------------------------------------+
|                           com.arise.ui                                |
|  Menu  --->  InputValidator  --->  ConsoleUtils (sole Scanner/ANSI)   |
+---+-------------------------------------------------------------------+
    |
    v
+--------------------------+   +----------------------------------------+
|    com.arise.service     |   |          com.arise.exception           |
| - BMICalculator          |   | - InvalidInputException (unchecked)    |
| - CalorieCalculator      |   +----------------------------------------+
| - WorkoutManager         |
| - ProgressReport         |
+-----------+--------------+
            |
            v
+--------------------------+
|     com.arise.model      |
| - User                   |
| - Workout                |
| - FitnessGoal            |
| - ExerciseType (enum)    |
+--------------------------+
```

---

## Formulas Used

### Body Mass Index (BMI)

```text
BMI = weightKg / (heightCm / 100.0)^2
```

WHO Categories:
- `< 18.5` : Underweight
- `18.5 - < 25.0` : Normal
- `25.0 - < 30.0` : Overweight
- `>= 30.0` : Obese

### Calories Burned (MET Formula)

```text
caloriesPerMinute = MET * 3.5 * weightKg / 200.0
calories          = caloriesPerMinute * durationMinutes
```

MET Values (`ExerciseType`):
- `Running`: `9.8`
- `Swimming`: `8.0`
- `Cycling`: `7.5`
- `Weightlifting`: `6.0`
- `Walking`: `3.5`
- `Yoga`: `2.5`

### Weekly Goal Progress

- Counts workouts within the current ISO week (**Monday** `LocalDate.with(DayOfWeek.MONDAY)` through **Sunday** `plusDays(6)`).
- Format: `<completed> / <target> (<percentage>%)`, where percentage is capped at `100%` while the real completed count is preserved.

---

## Phase 2 Roadmap (Future Enhancements)

- Add persistent storage (`FileManager` with `.dat` files or JDBC + MySQL).
- Build a JavaFX desktop dashboard.
- Add multi-user support and PDF report export.
