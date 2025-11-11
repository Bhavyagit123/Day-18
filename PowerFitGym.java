package com.codegnan.oopexamples;

import java.util.Scanner;

public class PowerFitGym {
	    String name;
	    String planType;
	    double fee;

	    // Constructor with validation
	    PowerFitGym(String name, String planType, double fee) {
	        if (name == null || name.trim().isEmpty()) {
	            throw new IllegalArgumentException("Error: Name cannot be empty");
	        }
	        if (planType == null || planType.trim().isEmpty()) {
	            throw new IllegalArgumentException("Error: Plan type cannot be empty");
	        }
	        if (fee <= 0) {
	            throw new IllegalArgumentException("Error: Fee must be positive");
	        }

	        this.name = name;
	        this.planType = planType;
	        this.fee = fee;
	    }

	    // Display method
	    void displayMembership() {
	        System.out.println("Member: " + name + ", Plan: " + planType + ", Fee: " + fee);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        String name = sc.nextLine();
	        String planType = sc.nextLine();
	        double fee = sc.nextDouble();

	        try {
	        	PowerFitGym m = new PowerFitGym(name, planType, fee);
	            m.displayMembership();
	        } catch (IllegalArgumentException e) {
	            System.out.println(e.getMessage());
	        }
	    }

}
