package com.arise.model;

/**
 * Stores the user's personal profile details.
 */
public class User {

    private static final double CM_PER_METER = 100.0;

    private String name;
    private int age;
    private double heightCm;
    private double weightKg;

    /**
     * Creates a new user profile.
     *
     * @param name     user's name
     * @param age      age in years
     * @param heightCm height in centimeters
     * @param weightKg weight in kilograms
     */
    public User(String name, int age, double heightCm, double weightKg) {
        this.name = name;
        this.age = age;
        this.heightCm = heightCm;
        this.weightKg = weightKg;
    }

    /**
     * Gets the user's name.
     *
     * @return user's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the user's name.
     *
     * @param name new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the user's age.
     *
     * @return user's age
     */
    public int getAge() {
        return age;
    }

    /**
     * Sets the user's age.
     *
     * @param age new age
     */
    public void setAge(int age) {
        this.age = age;
    }

    /**
     * Gets the user's height in centimeters.
     *
     * @return height in centimeters
     */
    public double getHeightCm() {
        return heightCm;
    }

    /**
     * Sets the user's height in centimeters.
     *
     * @param heightCm new height in centimeters
     */
    public void setHeightCm(double heightCm) {
        this.heightCm = heightCm;
    }

    /**
     * Gets the user's weight in kilograms.
     *
     * @return weight in kilograms
     */
    public double getWeightKg() {
        return weightKg;
    }

    /**
     * Sets the user's weight in kilograms.
     *
     * @param weightKg new weight in kilograms
     */
    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }

    /**
     * Converts height from centimeters to meters.
     *
     * @return height in meters
     */
    public double getHeightMeters() {
        return heightCm / CM_PER_METER;
    }

    /**
     * Returns a formatted profile summary.
     */
    @Override
    public String toString() {
        return String.format(
                "Name   : %s%nAge    : %d years%nHeight : %.1f cm (%.2f m)%nWeight : %.1f kg",
                name, age, heightCm, getHeightMeters(), weightKg
        );
    }
}
