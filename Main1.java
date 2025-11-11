package com.codegnan.oopexamples;

import java.util.Scanner;

public class Main1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
	        Scanner scanner = new Scanner(System.in);

	        try {
	            // Taking input
	            String name = scanner.nextLine();
	            int rollNumber = scanner.nextInt();
	            int grade = scanner.nextInt();

	            // Creating student object
	            GreenWood student = new GreenWood(name, rollNumber, grade);

	            // Displaying profile
	            student.showProfile();

	        } catch (Exception e) {
	            // Handling invalid input errors
	            System.out.println("Error: " + e.getMessage());
	        }

	        scanner.close();

	}

}
