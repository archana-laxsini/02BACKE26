/**
 * S01 - Java Fundamentals
 */
public class Main {
    /**
     * Main method - Entry point of the Java program.
     */
    public static void main(String[] args) {
        // Print statements
        System.out.println("===== JAVA FUNDAMENTALS =====");
        System.out.println("Welcome to my first Java project!");

        // Variables
        String name = "Archana";
        int age = 19;
        double percentage = 83.9;
        char grade = 'A';
        boolean isStudent = true;
        
        // Constant
        final String COLLEGE = "PSGR Krishnammal College";

        // Display variable values
        System.out.println("\n===== STUDENT DETAILS =====");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Percentage: " + percentage);
        System.out.println("Grade: " + grade);
        System.out.println("Student: " + isStudent);
        System.out.println("College: " + COLLEGE);

        // Calling custom methods
        displayWelcome();
        calculateTotal(100,200);
    }

    /**
     * Displays a welcome message.
     */
    public static void displayWelcome() {
        System.out.println("\nWelcome to Java programming!");
    }

    /**
     * Calculates and displays the sum of two numbers.
     */
    public static void calculateTotal(int a, int b) {
        int total = a + b;
        System.out.println("Total: " + total);
    }
}

