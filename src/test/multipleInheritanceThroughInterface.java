package test;


 
//🇮🇳 Indian Traffic Rules (Interface)
interface IndianTraffic {
 void stop();
 void go();
}

//🔋 Electric Vehicle Rules (Interface)
interface ElectricVehicle {
 void charge();
 void batteryHealth();
}

//🚗 Fully Automatic Car Implementing BOTH (Multiple Inheritance)
class AutoCar implements IndianTraffic, ElectricVehicle {

 @Override
 public void stop() {
     System.out.println("AutoCar → Following Indian rule: Car stopped at RED.");
 }

 @Override
 public void go() {
     System.out.println("AutoCar → Following Indian rule: Car moving on GREEN.");
 }

 @Override
 public void charge() {
     System.out.println("AutoCar → Charging battery at station.");
 }

 @Override
 public void batteryHealth() {
     System.out.println("AutoCar → Battery health is 85%.");
 }

 // Car-specific feature
 public void autoDrive() {
     System.out.println("AutoCar → Driving autonomously.");
 }
}

//MAIN CLASS
public class multipleInheritanceThroughInterface {
 public static void main(String[] args) {

     AutoCar car = new AutoCar();
     // allows access to all methods from both interfaces and specific class methods also s
     
     
     // IndianTraffic it = new AutoCar(); // Using interface reference 
     // only allows access to IndianTraffic methods
     // ElectricVehicle ec = new AutoCar(); // Using interface reference
     // only allows access to ElectricVehicle methods

     //
     car.stop();
     car.go();
     
     // ElectricVehicle methods
     car.charge();
     car.batteryHealth();
     
     // Car-specific method
     car.autoDrive();
 }
}
