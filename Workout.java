package com.codegnan.oopexamples;

public class Workout {
	 // Instance variables
    private String name;
    private int steps;
    private double calories;

    // Constructor with validation
    public Workout(String name, int steps, double calories) throws Exception {
        if (name == null || name.trim().isEmpty()) {
            throw new Exception("Name cannot be empty");
        }
        if (steps < 0) {
            throw new Exception("Steps must be non-negative");
        }
        if (calories < 0) {
            throw new Exception("Calories burned must be non-negative");
        }

        this.name = name;
        this.steps = steps;
        this.calories = calories;
    }

    // Method to display workout details
    public void displayWorkout() {
        System.out.printf("User: %s, Steps: %d, Calories Burned: %.2f%n", name, steps, calories);
    }

}
