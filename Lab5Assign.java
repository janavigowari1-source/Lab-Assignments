package com.labs;
/*Product Billing System

Create a Product class with:
Product ID
Product name
Price
Quantity

Requirements:
Accept product details.
Calculate total price.
Apply a 10% discount if the total exceeds ₹5,000.
Display the final bill.*/
import java.util.Scanner;

class Product {

    private int productId;
    private String productName;
    private double price;
    private int quantity;

    // Constructor
    Product(int productId, String productName,
            double price, int quantity) {

        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // Calculate total price
    double calculateTotal() {
        return price * quantity;
    }

    // Calculate discount
    double calculateDiscount() {
        double total = calculateTotal();

        if (total > 5000) {
            return total * 0.10;
        }

        return 0;
    }

    // Display bill
    void displayBill() {

        double total = calculateTotal();
        double discount = calculateDiscount();
        double finalAmount = total - discount;

        System.out.println("\n------ PRODUCT BILL ------");
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: " + total);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + finalAmount);
    }
}


public class Lab5Assign {
	

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Product Name: ");
        String name = sc.next();

        System.out.print("Enter Product Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        Product p = new Product(id, name, price, quantity);

        p.displayBill();

        sc.close();


	}

}
