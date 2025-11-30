package test;

public class staticKeyword {
	
	// Static keyword in Java is used to indicate that a member (variable or method) belongs to the class itself rather than to instances of the class.
	// Static members can be accessed without creating an instance of the class.
	// Static variables are shared among all instances of the class, while static methods can be called without an instance.
	// Static members are initialized when the class is loaded, and they can be accessed using the class name.
	// In this example, we will demonstrate the use of static variables and methods in a simple class called Counter.
	
	static class Counter {
		// Static variable to keep track of the count
		static int count = 0;

		// Static method to increment the count
		static void increment() {
			count++;
		}

		// Static method to get the current count
		static int getCount() {
			return count;
		}
	}
	
	// Main method to demonstrate the use of static keyword

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Increment the count using the static method
		Counter.increment();
		

	}

}
