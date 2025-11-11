package com.codegnan.oopexamples;

import java.util.Scanner;

public class Product {
	    String name;
	    double price;
	    int quantity;

	    // Constructor with validation
	    Product(String name, double price, int quantity) {
	        if (name == null || name.trim().isEmpty()) {
	            throw new IllegalArgumentException("Error: Name cannot be empty");
	        }
	        if (price <= 0) {
	            throw new IllegalArgumentException("Error: Price must be positive");
	        }
	        if (quantity < 0) {
	            throw new IllegalArgumentException("Error: Quantity must be non-negative");
	        }

	        this.name = name;
	        this.price = price;
	        this.quantity = quantity;
	    }

	    // Display method
	    void displayProduct() {
	        System.out.printf("Product: %s, Price: %.2f, Quantity: %d%n", name, price, quantity);
	    }
	


	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        String name = sc.nextLine();
	        double price = sc.nextDouble();
	        int quantity = sc.nextInt();

	        try {
	            Product p = new Product(name, price, quantity);
	            p.displayProduct();
	        } catch (IllegalArgumentException e) {
	            System.out.println(e.getMessage());
	        }
	    }

}
