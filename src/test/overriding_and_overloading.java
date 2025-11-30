package test;

public class overriding_and_overloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Create instances of Dog and Cat
		
		

	}
	
	//parent class
	class Animal {
		void sound() {
			System.out.println("Animal makes a sound");
		}
		
		void eat() {
			System.out.println("Animal eats food");
		}
	}
	
	//child class
	class Dog extends Animal {
		// Overriding the sound method
		@Override
		void sound() {
			System.out.println("Dog barks");
		}
		
		// Overloading the eat method
		void eat(String food) {
			System.out.println("Dog eats " + food);
		}
		
		// Overloading the eat method with different parameters
		void eat(int quantity) {
			System.out.println("Dog eats " + quantity + " units of food");
		}
	}
	
	//child class
	class Cat extends Animal {
		// Overriding the sound method
		@Override
		void sound() {
			System.out.println("Cat meows");
		}
		
		// Overloading the eat method
		void eat(String food) {
			System.out.println("Cat eats " + food);
		}
		
		// Overloading the eat method with different parameters
		void eat(int quantity) {
			System.out.println("Cat eats " + quantity + " units of food");
		}
	}

}
