package test;

//🌍 Interface 1: World Traffic Rules
interface WorldTraffic2 {
 void stop();       // Red
 void go();         // Green
 void waitNow();    // Yellow
}

//🌎 Interface 2: Continental Traffic Rules
interface ContinentalTraffic {
 void fogLight();   // For Europe/US regions
 void speedLimit(); // Speed rules
}

//🇮🇳 India Traffic System implementing BOTH interfaces
class IndiaTraffic2 implements WorldTraffic, ContinentalTraffic {

 // WorldTraffic methods
 @Override
 public void stop() {
     System.out.println("INDIA → RED: Stop immediately.");
 }

 @Override
 public void go() {
     System.out.println("INDIA → GREEN: Move ahead.");
 }

 @Override
 public void waitNow() {
     System.out.println("INDIA → YELLOW: Slow down, be ready.");
 }

 // ContinentalTraffic methods
 @Override
 public void fogLight() {
     System.out.println("INDIA → Using fog lights during smog/winter.");
 }

 @Override
 public void speedLimit() {
     System.out.println("INDIA → Speed limit 60 km/h inside city.");
 }

 // India-specific feature
 public void autoCamera() {
     System.out.println("INDIA → Auto camera captures violators.");
 }
}

//🚗 Main Class to Test
public class TrafficTest {
 public static void main(String[] args) {

     IndiaTraffic2 india = new IndiaTraffic2();

     india.stop();
     india.waitNow();
     india.go();

     india.fogLight();
     india.speedLimit();

     india.autoCamera();
 }
}
