package test;

// super keyword in Java is used to refer to the immediate parent class object.
// It can be used to access parent class methods, constructors, and variables.
// The super keyword is particularly useful in inheritance, where a derived class needs to access methods or constructors of its base class.
// In this example, we will demonstrate the use of the super keyword in a simple inheritance scenario with classes Animal, Dog, and Cat.
// super keyword in Java is used to refer to the immediate parent class object.
// super constructor is used to first line always 
// 

public class super_keyword {
	// Base class
	class Animal {
		String name;

		Animal(String name) { // super constructor
			this.name = name;
		}

		void display() {// Method to display the name of the animal
			System.out.println("Animal Name: " + name);
		}
	}
	// Derived class
	
	class Dog extends Animal {// Inheritance from Animal class
		String breed;

		Dog(String name, String breed) {// Constructor for Dog class
			// Call the constructor of the base class
			super(name);
			this.breed = breed;
		}

		void display() {
			// Call the display method of the base class
			super.display();
			System.out.println("Dog Breed: " + breed);
		}
	}
	
	// Derived class
	class Cat extends Animal {
		String color;

		Cat(String name, String color) {
			// Call the constructor of the base class
			super(name);
			this.color = color;
		}

		void display() {
			// Call the display method of the base class
			super.display();
			System.out.println("Cat Color: " + color);
		}
	}
	
	
	
	// Main method to demonstrate the use of super keyword
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		super_keyword sk = new super_keyword();
		// Create an instance of Dog
//		sk.Dog dog = sk.new Dog("Buddy", "Golden Retriever");
//		// Create an instance of Cat
//		sk.Cat cat = sk.new Cat("Whiskers", "Tabby");
		
		

	}

}
