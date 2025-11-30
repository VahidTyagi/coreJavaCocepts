package test;


		// TODO Auto-generated method stub
		
		// class vs interface
		// only difference is that class can have method body but 
		// interface cannot have method body
		// in interface only defined signature of method. 
		// for example: class can have method like this:
		// public void methodName() {
		//     System.out.println("Method body");
		//	// }
		// but interface cannot have method body like this:
		// public void methodName() {
		//     System.out.println("Method body");
		// }
		// instead interface can have method like this:
		// public void methodName();
		// and then class can implement this interface and provide the method body
		// for example:
		// interface MyInterface {
		//     void methodName();
		//	benefit of interface: 
		// 
		
		
		// one scenario: 
		
	/*
	 * 
	 ✅ Class vs Interface (Simple Explanation)
1. Class

✔ Blueprint of an object
✔ Can have both implemented methods + variables
✔ Supports inheritance
✔ Can create objects
✔ Can have constructor

Example:
A real traffic system that actually works, stores timings, and controls signals.

2. Interface

✔ 100% abstraction (rules / contract)
✔ Methods have no body (Java 8 allows default & static)
✔ A class must implement the interface
✔ Cannot create objects
✔ No constructor

Example:
"World Traffic Rules" — instructions only, no implementation.

✅ Real-World Example (Your Scenario)
🌍 World Traffic System (Interface)

Red → stop()

Green → go()

Yellow → wait()

These are universal rules, every country must follow.

🇮🇳 India Traffic System (Class)**

India will:

follow world traffic rules

but can add extra features (horn prohibition, timer, auto camera)

or modify timings
	 * 	
	 */
		
		
		// 🌍 WORLD TRAFFIC SYSTEM - Interface (Rules Only)
		interface WorldTraffic {
			// we can defined variables in interface but they are by default public static final
			// if no defined public, it's still behave public 
			public static final int RED_LIGHT_DURATION = 60; // seconds
			
		    void stop();   // Red
		    void go();     // Green
		    void waitNow(); // Yellow
		}

		// 🇮🇳 INDIA TRAFFIC SYSTEM - Class (Implements World Rules + Own rules)
		class IndiaTraffic implements WorldTraffic {

		    @Override
		    public void stop() {
		        System.out.println("RED Light: Vehicles must STOP in India.");
		    }

		    @Override
		    public void go() {
		        System.out.println("GREEN Light: Vehicles can GO in India.");
		    }

		    @Override
		    public void waitNow() {
		        System.out.println("YELLOW Light: Vehicles should WAIT in India.");
		    }

		    // India’s own additional rule
		    public void autoCamera() {
		        System.out.println("If someone breaks signal → Auto Camera takes picture.");
		    }
		}

		// 🚗 MAIN CLASS (RUN PROGRAM)
		public class interfaceANDclass {
		    public static void main(String[] args) {

		        //IndiaTraffic india = new IndiaTraffic();
		    	// Using class reference -> right way to run autoCamera() method
		    	WorldTraffic standard = new IndiaTraffic(); // Using interface reference -> also right but 
		    	// not run the autoCamera() method

		    	standard.stop();
		    	standard.waitNow();
		    	standard.go();

		        // India-specific feature
		        IndiaTraffic india = new IndiaTraffic();
		        india.autoCamera();
		        
		        
		        // Accessing the constant from the interface
		        System.out.println("RED Light Duration in India: " + WorldTraffic.RED_LIGHT_DURATION + " seconds");
		    }
		}
	
		
		
		

