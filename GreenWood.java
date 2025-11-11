package com.codegnan.oopexamples;

public class GreenWood {
	private String name;
    private int rollNumber;
    private int grade;

    // Constructor with validation
    public GreenWood(String name, int rollNumber, int grade) throws Exception {
        if (name == null || name.trim().isEmpty()) {
            throw new Exception("Name cannot be empty");
        }
        if (rollNumber <= 0) {
            throw new Exception("Roll number must be positive");
        }
        if (grade < 1 || grade > 12) {
            throw new Exception("Grade level must be between 1 and 12");
        }

        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
    }

    // Method to display student profile
    public void showProfile() {
        System.out.println("Name: " + name + ", Roll Number: " + rollNumber + ", Grade: " + grade);
    }
}


