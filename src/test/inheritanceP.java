package test;


		// TODO Auto-generated method stub
		/*
		 * 
		 * One-line meanings:

Class → Blueprint to create objects.

Abstract Class → Partial blueprint (some methods defined, some incomplete).

Interface → 100% rulebook (no implementation, only method declaration).

Inheritance → "extends" keyword → reuse parent class.
		 */

		
		
		
		// Parent Class
		class Vehicle {
		    public void start() {
		        System.out.println("Vehicle is starting...");
		    }

		    public void stop() {
		        System.out.println("Vehicle is stopping...");
		    }
		}

		// Child Class (Single Inheritance)
		class Car3 extends Vehicle {
		    public void musicSystem() {
		        System.out.println("Car music system ON");
		    }
		}

		// Grandchild (Multilevel Inheritance)
		class ElectricCar extends Car3 {
		    public void chargeBattery() {
		        System.out.println("Electric car battery charging...");
		    }
		}

		// Main Class
		public class inheritanceP {
		    public static void main(String[] args) {

		        System.out.println("=== VEHICLE ===");
		        Vehicle v = new Vehicle();
		        v.start();
		        v.stop();

		        System.out.println("\n=== CAR ===");
		        Car3 c = new Car3();
		        c.start();         // inherited
		        c.musicSystem();
		        c.stop();          // inherited

		        System.out.println("\n=== ELECTRIC CAR ===");
		        ElectricCar e = new ElectricCar();
		        e.start();         // inherited from Vehicle
		        e.musicSystem();   // inherited from Car
		        e.chargeBattery(); // its own method
		        e.stop();          // inherited
		    }
		}



/*


✅ 1. What is Inheritance?

Inheritance is a mechanism in Java where one class (child/subclass) can reuse, extend, or modify the features (fields + methods) of another class (parent/superclass).

Simple meaning:
Bachcha apne parents ki properties ko inherit karta hai.

✔ Why do we need Inheritance?

Code reusability (reuse parent code).

Avoid duplication (DRY).

Faster development.

Better organization (hierarchy).

Common features in one place, special features in child.

✔ What if Java had no inheritance?

Every class would need to rewrite common logic → duplicate code

No code structure

More bugs, more maintenance

No polymorphism



✅ 2. Difference: Class vs Abstract Class vs Interface vs Inheritance
Feature	Class	Abstract Class	Interface	Inheritance
Purpose	Create objects	Provide partial implementation	Provide contract (rules)	Mechanism (extends/implements)
Methods	Concrete only	Concrete + abstract	Abstract + default + static	How child gains parent’s properties
Variables	Allowed	Allowed	Public static final only	Not a separate structure
Object creation	Yes	No	No	NA
Multiple inheritance	No	No	Yes	Child can extend only 1 class





*/