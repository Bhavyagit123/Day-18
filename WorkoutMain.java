package com.codegnan.oopexamples;

import java.util.Scanner;

public class WorkoutMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        try {
            // Taking input
            String name = scanner.nextLine();
            int steps = scanner.nextInt();
            double calories = scanner.nextDouble();

            // Creating Workout object
            Workout record = new Workout(name, steps, calories);

            // Displaying workout details
            record.displayWorkout();

        } catch (Exception e) {
            // Handling validation errors
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();

	}

}
