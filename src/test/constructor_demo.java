package test;
// Compare this snippet from javaCoreConcepts/src/test/ArrayDemo.java:
public class constructor_demo {
	
	// Default constructor
	constructor_demo() {
		System.out.println("Default constructor called");
	}
	// Parameterized constructor with one parameter
	constructor_demo(int a) {
		System.out.println("Parameterized constructor with one parameter called: " + a);
	}
	// Parameterized constructor with two parameters
	constructor_demo(int a, int b) {
		System.out.println("Parameterized constructor with two parameters called: " + a + ", " + b);
	}
	// Constructor with three parameters
	constructor_demo(int a, int b, int c) {
		System.out.println("Parameterized constructor with three parameters called: " + a + ", " + b + ", " + c);
	}
	// Constructor with four parameters
	constructor_demo(int a, int b, int c, int d) {
		System.out.println("Parameterized constructor with four parameters called: " + a + ", " + b + ", " + c + ", " + d);
	}
	
	// Constructor with five parameters

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		constructor_demo obj1 = new constructor_demo();
		constructor_demo obj2 = new constructor_demo(10);
		constructor_demo obj3 = new constructor_demo(20, 30);
		constructor_demo obj4 = new constructor_demo(40, 50, 60);
		
		System.out.println("Creating an object with four parameters:");
		
			
		

	}

}
