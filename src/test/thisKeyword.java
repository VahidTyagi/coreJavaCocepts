package test;

public class thisKeyword {
	
	// This keyword in Java is used to refer to the current object.
	// It can be used to access instance variables, methods, and constructors of the current class.
	// It is particularly useful when there is a naming conflict between instance variables and parameters of a method or constructor.
	class Person {
		String name;
		int age;

		// Constructor with parameters
		Person(String name, int age) {
			// Use this keyword to refer to the instance variables
			this.name = name;
			this.age = age;
		}

		// Method to display the person's details
		void display() {
			System.out.println("Name: " + this.name + ", Age: " + this.age);
		}
	}
	
	// Main method to demonstrate the use of this keyword
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		thisKeyword demo = new thisKeyword();
		// Create an object of the Person class
		Person person = demo.new Person("Alice", 30);
		// Display the person's details
		person.display();
		System.out.println("This keyword example completed.");
		// Create another object of the Person class
		Person person2 = demo.new Person("Bob", 25);
		// Display the second person's details
		person2.display();
		System.out.println("This keyword example completed for second person.");
		System.out.println("This keyword example completed for second person.");
		
	}

}
