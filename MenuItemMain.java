package com.codegnan.oopexamples;

import java.util.Scanner;

public class MenuItemMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        try {
            // Taking input
            String name = scanner.nextLine();
            double price = scanner.nextDouble();
            scanner.nextLine(); // consume newline
            String category = scanner.nextLine();

            // Creating MenuItem object
            MenuItem item = new MenuItem(name, price, category);

            // Displaying menu item details
            item.displayDetails();

        } catch (Exception e) {
            // Handling validation errors
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();

	}

}
