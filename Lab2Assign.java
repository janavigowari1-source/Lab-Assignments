package com.labs;
abstract class Vehicle{
	abstract void start();
}
class Car extends Vehicle{

	@Override
	void start() {
		System.out.println("Car Started!!!!");
		
	}
	
}
class Bike extends Vehicle{

	@Override
	void start() {
		System.out.println("Bike Started!!!!");
		
	}
	
}
public class Lab2Assign {

	public static void main(String[] args) {
		Car c = new Car();
		c.start();
		Bike b = new Bike();
		b.start();

	}

}
