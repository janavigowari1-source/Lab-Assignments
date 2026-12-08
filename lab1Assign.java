package com.labs;
/*Problem Statement
Develop a Restaurant Management System using Java. 
The application should allow customers to select food items, place orders, 
calculate bills, and exit the application.
========== RESTAURANT MANAGEMENT SYSTEM ==========
1. Display Food Menu
2. Place Food Order
3. Calculate Total Bill
4. Apply Discount
5. Cancel Order
6. Exit
Enter Your Choice:
*/
import java.util.Scanner;

public class lab1Assign {
	static Scanner sc = new Scanner(System.in);
    static double totalBill = 0;
    static double discountPercent = 0;

	static void displayFoodMenu() {
        System.out.println("\n--- FOOD MENU ---");
        System.out.println("1. Pizza  - Rs.200");
        System.out.println("2. Burger - Rs.100");
        System.out.println("3. Pasta  - Rs.150");
        System.out.println("4. Fries  - Rs.80");
        System.out.println("5. Coffee - Rs.60");
        System.out.println();
    }
	static void placeOrder() {
        System.out.print("Enter food number (1-5): ");
        int item = sc.nextInt();

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        double price = 0;

        if (item == 1) {
            price = 200;
        } else if (item == 2) {
            price = 100;
        } else if (item == 3) {
            price = 150;
        } else if (item == 4) {
            price = 80;
        } else if (item == 5) {
            price = 60;
        } else {
            System.out.println("Invalid food item!\n");
            return;
        }

        double itemCost = price * qty;
        totalBill = totalBill + itemCost;
        System.out.println("Item cost: Rs." + itemCost + "\n");
    }
	static void calculateTotalBill() {
        double discountAmount = (totalBill * discountPercent) / 100;
        double finalBill = totalBill - discountAmount;

        System.out.println("\n--- BILL ---");
        System.out.println("Bill before discount: Rs." + totalBill);
        System.out.println("Discount (" + discountPercent + "%): Rs." + discountAmount);
        System.out.println("Final Bill: Rs." + finalBill + "\n");
    }

    static void applyDiscount() {
        System.out.print("\nEnter discount percentage: ");
        discountPercent = sc.nextDouble();
        System.out.println("Discount applied: " + discountPercent + "%\n");
    }

    static void cancelOrder() {
        totalBill = 0;
        discountPercent = 0;
        System.out.println("\nOrder canceled.\n");
    }

	public static void main(String[] args) {
		 int choice;
		 System.out.println("========== RESTAURANT MANAGEMENT SYSTEM ==========");
	        do {
	            
	            System.out.println();
	            System.out.println("1. Display Food Menu");
	            System.out.println("2. Place Food Order");
	            System.out.println("3. Apply Discount");
	            System.out.println("4. Calculate Total Bill");
	            System.out.println("5. Cancel Order");
	            System.out.println("6. Exit");
	            System.out.println();
	            System.out.print("Enter Your Choice:");

	            choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    displayFoodMenu();
	                    break;
	                case 2:
	                    placeOrder();
	                    break;
	                case 3:
	                    applyDiscount();
	                    break;
	                case 4:
	                    calculateTotalBill();
	                    break;
	                case 5:
	                    cancelOrder();
	                    break;
	                case 6:
	                    System.out.println("Thank you! Bye.");
	                    break;
	                default:
	                    System.out.println("Please enter 1 to 6 only.");
	            }
	        } while (choice != 6);


		sc.close();
	}

}
