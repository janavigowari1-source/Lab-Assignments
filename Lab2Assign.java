package com.labs;

/*Vehicle System
Create an abstract class Vehicle.
Declare an abstract method start().
Create Car and Bike subclasses.
Implement the start method differently
*/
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
