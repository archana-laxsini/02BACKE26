
import java.util.Scanner;
/**
 * Program to validate whether the entered number is even.
 * The program continues asking until a valid even number is entered.
 */
public class EvenNumberValidator {
    /**
     * Checks whether the given number is even.
     * @param number the number to be checked
     * @return true if the number is even, otherwise false
     */
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }
    /**
     * Main method to get input from the user
     * and validate the even number.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number;
        while (true) {
            System.out.print("Please enter an even number: ");
            number = sc.nextInt();
            if (isEven(number)) {
                System.out.println(
                    "You entered a valid even number: " + number);
                break;
            } else {
                System.out.println("That's not an even number.");
                System.out.println("Please try again.");
            }
        }
        sc.close();
    }
}
