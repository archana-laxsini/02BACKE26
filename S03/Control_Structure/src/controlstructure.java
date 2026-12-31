import java.util.Scanner;
/**
 * Program to print a right-angled triangle
 * using nested loops.
 */
public class controlstructure {
    /**
     * Main method to execute the program.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int rows = sc.nextInt();
        demonstrateNestedLoops(rows);
        sc.close();
    }
    /**
     * Demonstrates nested loops to print a
     * right-angled triangle of asterisks.
     * @param rows number of rows to print
     */
    public static void demonstrateNestedLoops(int rows) {
        System.out.println("\n--- Demonstrating nested loops ---");
        System.out.println("Creating a right-angled triangle:");
        // The outer loop handles the rows
        for (int i = 1; i <= rows; i++) {
            // The inner loop handles the columns
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println(); // Move to the next line
        }
    }
}
