package com.codegnan.oopexamples;

import java.util.Scanner;

public class SkyHighAirlines {
	String flightNumber;
    String destination;
    double fare;

    // Constructor with validation
    SkyHighAirlines(String flightNumber, String destination, double fare) {
        if (flightNumber == null || flightNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Flight number cannot be empty");
        }
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Destination cannot be empty");
        }
        if (fare <= 0) {
            throw new IllegalArgumentException("Error: Fare must be positive");
        }

        this.flightNumber = flightNumber;
        this.destination = destination;
        this.fare = fare;
    }

    // Display details
    void displayFlight() {
        System.out.printf("Flight: %s, Destination: %s, Fare: %.2f%n", flightNumber, destination, fare);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String flightNumber = sc.nextLine();
        String destination = sc.nextLine();
        double fare = sc.nextDouble();

        try {
        	SkyHighAirlines f = new SkyHighAirlines(flightNumber, destination, fare);
            f.displayFlight();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

}
