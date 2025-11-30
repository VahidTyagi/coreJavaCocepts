package test;

//INTERFACE (Rules only) 
// IN Interface we have only abstract methods
interface TrafficRules {
 void stop();
 void go();
}

//ABSTRACT CLASS (Some rules + some implementation
// IN Abstract class we can have abstract methods and normal methods
abstract class Car2 {

 abstract void brake();     // rule
 abstract void accelerate(); // rule

 void musicSystem() {        // ready code
     System.out.println("All cars have a music system.");
 }
}

//NORMAL CLASS (Real implementation)
class Tesla2 extends Car2 implements TrafficRules {

 @Override
 public void stop() {
     System.out.println("Traffic Rule: Tesla stopped at Red.");
 }

 @Override
 public void go() {
     System.out.println("Traffic Rule: Tesla moving at Green.");
 }

 @Override
 void brake() {
     System.out.println("Tesla uses electric regenerative brakes.");
 }

 @Override
 void accelerate() {
     System.out.println("Tesla accelerates using electric motors.");
 }
}

//MAIN CLASS
public class class_vs_interface_vs_abstract {
 public static void main(String[] args) {

     // Create an instance of Tesla2
	 Tesla2 t = new Tesla2();
     
     // TrafficRules tr = new Tesla2(); // Using interface reference
     // Only allows access to TrafficRules methods
	 
	 	 // Car2 c = new Tesla2(); // Using abstract class reference
	 // Allows access to abstract methods and musicSystem()
	 
	 	 // Only allows access to Car2 methods
	 // t.stop(); // TrafficRules method
	 
	 // t.go(); // TrafficRules method
	 
	 // t.brake(); // Car2 abstract method
	 
	 // t.accelerate(); // Car2 abstract method
	 
	 // t.musicSystem(); // Car2 normal method
	 
	 // Using the Tesla2 instance to call methods
	 
	 // Accessing methods from TrafficRules interface
     

     t.stop();
     t.go();
     t.brake();
     t.accelerate();
     t.musicSystem();
 }
}
