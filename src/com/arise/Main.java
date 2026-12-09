package com.arise;

import com.arise.ui.Menu;

/**
 * Application entry point for ARISE (Personal Fitness and Workout Tracking System).
 *
 * @version 1.0.0
 */
public class Main {

    private Main() {
    }

    /**
     * Launches the ARISE console application.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.start();
    }
}
