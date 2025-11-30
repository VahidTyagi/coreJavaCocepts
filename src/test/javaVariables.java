package test;

public class javaVariables {
	
	// Local variables are declared within a method, constructor, or block and are only accessible within that scope.
	// Instance variables are declared within a class but outside
	// any method, constructor, or block. They are accessible to all methods of the class and are tied to the instance of the class.
	int instanceVariable = 10; // Instance variable
	
	// Static variables are declared with the static keyword and are shared among all instances of the class.
	static int staticVariable = 20; // Static variable
	// Final variables are declared with the final keyword and cannot be changed once initialized.
	final int finalVariable = 30; // Final variable
	// Method to demonstrate local variable
	void demonstrateLocalVariable() {
		int localVariable = 40; // Local variable
		System.out.println("Local Variable: " + localVariable);
	}
	// Method to demonstrate instance variable
	void demonstrateInstanceVariable() {
		System.out.println("Instance Variable: " + instanceVariable);
	}
	// Method to demonstrate static variable
	void demonstrateStaticVariable() {
		System.out.println("Static Variable: " + staticVariable);
	}
	
	//

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		javaVariables demo = new javaVariables();
		// Call method to demonstrate local variable
		demo.demonstrateLocalVariable();
		// Call method to demonstrate instance variable
		demo.demonstrateInstanceVariable();
		// Call method to demonstrate static variable
		demo.demonstrateStaticVariable();
		// Print final variable
		System.out.println("Final Variable: " + demo.finalVariable);
		// Accessing static variable directly using class name
		System.out.println("Accessing Static Variable Directly: " + javaVariables.staticVariable);
		// Accessing static variable using instance
		System.out.println("Accessing Static Variable Using Instance: " + demo.staticVariable);
		// Attempting to change final variable (will cause a compile-time error)
		// demo.finalVariable = 40; // Uncommenting this line will cause a compile-time error
		System.out.println("Java Variables example completed.");
		// Demonstrating the use of static variable
		javaVariables.staticVariable = 50; // Changing static variable
		System.out.println("Static Variable after change: " + javaVariables.staticVariable);
		// Demonstrating the use of instance variable
		demo.instanceVariable = 60; // Changing instance variable
		System.out.println("Instance Variable after change: " + demo.instanceVariable);
		// Demonstrating the use of final variable
		// demo.finalVariable = 70; // Uncommenting this line will cause a compile-time error
		System.out.println("Final Variable remains unchanged: " + demo.finalVariable);
		System.out.println("Java Variables example completed successfully.");
		System.out.println("Java Variables example completed successfully.");
		System.out.println("Java Variables example completed successfully.");
		System.out.println("Java Variables example completed successfully.");

	}

}
