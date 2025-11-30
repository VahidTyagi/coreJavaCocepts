package test;

public class javaALLVaariables {

    // ------------------------------
    // Instance Variables
    // ------------------------------
    String studentName = "Rahul";          // instance variable
    int marks = 85;                        // instance variable

    // ------------------------------
    // Static Variable
    // ------------------------------
    static String schoolName = "Delhi Public School"; // static/class variable

    // ------------------------------
    // Static Block
    // ------------------------------
    static {
        System.out.println("Static Block: School initialized");
        schoolName = "DPS International";  // initializing static variable
    }

    // ------------------------------
    // Instance Method
    // ------------------------------
    public void studentDetails() {
        int rollNumber = 101;  // this is local variable
        
        System.out.println("Student Name: " + studentName);
        System.out.println("Marks: " + marks);
        System.out.println("Roll Number (Local Variable): " + rollNumber);
    }

    // ------------------------------
    // Static Method
    // ------------------------------
    public static void displaySchool() {
        System.out.println("School Name (Static Variable): " + schoolName);
    }

    // ------------------------------
    // MAIN METHOD
    // ------------------------------
    public static void main(String[] args) {

        System.out.println("=== Accessing Static Method ===");
        javaALLVaariables.displaySchool();   // calling static method

        System.out.println("\n=== Creating Object ===");
        javaALLVaariables obj = new javaALLVaariables();
        obj.studentDetails();   // accessing instance + local variables
    }
}
