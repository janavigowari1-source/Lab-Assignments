package com.labs;

import java.util.InputMismatchException;
import java.util.Scanner;
class InsufficientBalanceException extends Exception {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}
public class Lab3Assign {
	    static double balance = 10000;
	    static Scanner sc = new Scanner(System.in);
	    static void checkBalance() {
	        System.out.println("\nCurrent Account Balance: Rs. " + balance);
	    }
	    static double readAmount() {
	        double amount;
	        try {
	            System.out.print("Enter amount: ");
	            amount = sc.nextDouble();
	            sc.nextLine();
	            if (amount <= 0) {
	                throw new IllegalArgumentException(
	                    "Amount must be greater than zero."
	                );
	            }
	            return amount;
	        } catch (InputMismatchException e) {
	            sc.nextLine();
	            throw new IllegalArgumentException(
	                "Invalid input! Please enter numbers only."
	            );
	        }
	    }
	    
	    static void depositMoney() {
	        try {
	            double amount = readAmount();
	            balance = balance + amount;
	            System.out.println("Money deposited successfully!");
	            System.out.println("Updated Balance: Rs. " + balance);
	        } catch (IllegalArgumentException e) {
	            System.out.println("Error: " + e.getMessage());
	        }
	    }

	    static void withdrawMoney() {
	        try {
	            double amount = readAmount();
	            if (amount > balance) {
	                throw new InsufficientBalanceException(
	                    "Insufficient account balance!"
	                );
	            }
	            balance = balance - amount;
	            System.out.println("Money withdrawn successfully!");
	            System.out.println("Remaining Balance: Rs. " + balance);

	        } catch (InsufficientBalanceException e) {

	            System.out.println("Error: " + e.getMessage());

	        } catch (IllegalArgumentException e) {

	            System.out.println("Error: " + e.getMessage());

	        }
	    }


	public static void main(String[] args) {
		 int choice = 0;
	        System.out.println("===========BANK MANAGEMENT SYSTEM===========");
	        System.out.println("Initial Balance: Rs. " + balance);
	        do {
	            System.out.println("\n--------- MAIN MENU ---------");
	            System.out.println("1. Check Account Balance");
	            System.out.println("2. Deposit Money");
	            System.out.println("3. Withdraw Money");
	            System.out.println("4. Exit");
	            try {
	                System.out.print("Enter your choice: ");
	                choice = sc.nextInt();
	                sc.nextLine();
	                switch (choice) {
	                    case 1:
	                        checkBalance();
	                        break;
	                    case 2:
	                        depositMoney();
	                        break;

	                    case 3:
	                        withdrawMoney();
	                        break;
	                    case 4:
	                        System.out.println(
	                            "Thank you!"
	                        );
	                        break;

	                    default:
	                        System.out.println(
	                            "Invalid choice! Please select 1 to 4."
	                        );
	                }
	            } catch (InputMismatchException e) {
	                System.out.println(
	                    "Invalid input! Please enter numbers only."
	                );
	                sc.nextLine();
	                choice = 0;
	            } finally {
	                System.out.println("-------------------------------");
	            }
	        } while (choice != 4);

	}

}
