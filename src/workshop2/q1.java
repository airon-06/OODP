package workshop2;
class Vehicle {
	void start() {
		System.out.println("Vehicle Start. ");
	}
}
class Car extends Vehicle{
	void start() {
		System.out.println("The car has started.");
	}
}
public class q1 {
	public static void main(String[] args) {
		Car c = new Car();
		c.start();
	}
}
