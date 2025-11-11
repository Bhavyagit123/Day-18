package com.codegnan.oopexamples;

import java.util.Scanner;

public class CityParking {
	String type;
    String license;
    int hours;

    // Constructor with validation
    CityParking(String type, String license, int hours) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Type cannot be empty");
        }
        if (license == null || license.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: License plate cannot be empty");
        }
        if (hours < 0) {
            throw new IllegalArgumentException("Error: Hours parked must be non-negative");
        }

        this.type = type;
        this.license = license;
        this.hours = hours;
    }

    // Display method
    void displayVehicle() {
        System.out.printf("Type: %s, License: %s, Hours Parked: %d%n", type, license, hours);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();
        String license = sc.nextLine();
        int hours = sc.nextInt();

        try {
        	CityParking v = new CityParking(type, license, hours);
            v.displayVehicle();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

}
