
import java.util.Scanner;

/**
 * Main application for the CampusFind Lost and Found System.
 * Manages item reports using a console-based menu.
 *
 * Command-line usage:
 * java CampusFindApp --max-reports=50
 *
 * @author Archana
 * @version 1.0
 */
public class CampusFindApp {

    /** Default maximum number of reports. */
    private static final int DEFAULT_MAX_REPORTS = 50;

    /** Maximum reports allowed in the current execution. */
    private static int maxReports;

    /** Array to store lost and found item objects. */
    private static ItemReport[] reports;

    /** Current number of reports. */
    private static int reportCount = 0;

    /** Scanner object for console input. */
    private static final Scanner sc = new Scanner(System.in);

    /**
     * Main method: starts the CampusFind application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {

        if (args.length > 0 && args[0].equals("--help")) {
            displayUsage();
            return;
        }

        try {
            maxReports = getMaxReports(args);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            displayUsage();
            return;
        }

        reports = new ItemReport[maxReports];

        displayWelcomeMessage();

        int choice;

        do {
            displayMenu();

            System.out.print("Enter your choice: ");
            choice = readNumber();

            switch (choice) {

                case 1:
                    addItem(true);
                    break;

                case 2:
                    addItem(false);
                    break;

                case 3:
                    viewReports();
                    break;

                case 4:
                    searchItem();
                    break;

                case 5:
                    claimItem();
                    break;

                case 6:
                    showStatistics();
                    break;

                case 7:
                    System.out.println("Thank you for using CampusFind!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }

    /**
     * Reads the maximum report count from command-line arguments.
     *
     * @param args command-line arguments
     * @return configured maximum report count
     * @throws IllegalArgumentException if the argument is invalid
     */
    private static int getMaxReports(String[] args) {

        if (args.length == 0) {
            return DEFAULT_MAX_REPORTS;
        }

        if (args.length != 1 ||
                !args[0].startsWith("--max-reports=")) {
            throw new IllegalArgumentException(
                    "Invalid command-line argument.");
        }

        try {
            int value = Integer.parseInt(
                    args[0].substring("--max-reports=".length()));

            if (value <= 0) {
                throw new IllegalArgumentException(
                        "Maximum reports must be greater than zero.");
            }

            return value;

        }
        catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Maximum reports must be a valid integer.");
        }
    }

    /**
     * Displays command-line usage instructions.
     */
    private static void displayUsage() {

        System.out.println("\nCampusFind Usage:");
        System.out.println("java CampusFindApp");
        System.out.println("java CampusFindApp --max-reports=30");
        System.out.println("java CampusFindApp --help");
    }

    /**
     * Displays the welcome message.
     */
    private static void displayWelcomeMessage() {

        System.out.println("================================");
        System.out.println("       CAMPUSFIND SYSTEM");
        System.out.println("================================");
        System.out.println("Maximum Reports: " + maxReports);
    }

    /**
     * Displays the main menu.
     */
    private static void displayMenu() {

        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Report Lost Item");
        System.out.println("2. Report Found Item");
        System.out.println("3. View All Reports");
        System.out.println("4. Search Item");
        System.out.println("5. Claim an Item");
        System.out.println("6. View Statistics");
        System.out.println("7. Exit");
        System.out.println("===============================");
    }

    /**
     * Reads and validates an integer from console input.
     *
     * @return valid integer entered by the user
     */
    private static int readNumber() {

        while (true) {

            try {
                return Integer.parseInt(sc.nextLine().trim());
            }
            catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    /**
     * Reads a non-empty string from the user.
     *
     * @param message input message
     * @return validated string
     */
    private static String readText(String message) {

        String value;

        do {
            System.out.print(message);
            value = sc.nextLine().trim();

            if (value.isEmpty()) {
                System.out.println("Input cannot be empty!");
            }

        } while (value.isEmpty());

        return value;
    }

    /**
     * Adds a lost or found item to the report array.
     *
     * @param isLost true for lost item, false for found item
     */
    private static void addItem(boolean isLost) {

        if (reportCount >= maxReports) {
            System.out.println("Report storage is full!");
            return;
        }

        String name = readText("Enter item name: ");
        String location = readText("Enter location: ");

        if (isLost) {
            reports[reportCount] = new LostItem(name, location);
        }
        else {
            reports[reportCount] = new FoundItem(name, location);
        }

        reportCount++;

        System.out.println("Report added successfully!");
    }

    /**
     * Displays all available item reports.
     */
    private static void viewReports() {

        if (reportCount == 0) {
            System.out.println("No reports available.");
            return;
        }

        for (int i = 0; i < reportCount; i++) {
            reports[i].displayDetails();
        }
    }

    /**
     * Searches reports using item name and optional location.
     * Uses overloaded search methods in ItemReport.
     */
    private static void searchItem() {

        if (reportCount == 0) {
            System.out.println("No reports available.");
            return;
        }

        String name = readText("Enter item name: ");

        System.out.print("Enter location (press Enter to skip): ");
        String location = sc.nextLine().trim();

        boolean found = false;

        for (int i = 0; i < reportCount; i++) {

            boolean match;

            if (location.isEmpty()) {
                match = reports[i].search(name);
            }
            else {
                match = reports[i].search(name, location);
            }

            if (match) {
                reports[i].displayDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Item not found!");
        }
    }

    /**
     * Claims an item using its report ID.
     */
    private static void claimItem() {

        if (reportCount == 0) {
            System.out.println("No reports available.");
            return;
        }

        System.out.print("Enter report ID: ");
        int id = readNumber();

        for (int i = 0; i < reportCount; i++) {

            if (reports[i].getId() == id) {

                if (reports[i].getStatus().equals("CLAIMED")) {
                    System.out.println("Already claimed!");
                }
                else {
                    reports[i].markClaimed();
                    System.out.println("Item claimed successfully!");
                }

                return;
            }
        }

        System.out.println("Invalid report ID!");
    }

    /**
     * Displays statistics about lost, found and claimed items.
     */
    private static void showStatistics() {

        int lost = 0;
        int found = 0;
        int claimed = 0;

        for (int i = 0; i < reportCount; i++) {

            if (reports[i] instanceof LostItem) {
                lost++;
            }
            else if (reports[i] instanceof FoundItem) {
                found++;
            }

            if (reports[i].getStatus().equals("CLAIMED")) {
                claimed++;
            }
        }

        int available = reportCount - claimed;

        double percentage = (reportCount == 0)
                ? 0
                : (claimed * 100.0 / reportCount);

        int roundedPercentage = (int) percentage;

        System.out.println("\n===== CAMPUSFIND STATISTICS =====");
        System.out.println("Total Reports : " + ItemReport.getTotalReports());
        System.out.println("Lost Items    : " + lost);
        System.out.println("Found Items   : " + found);
        System.out.println("Claimed Items : " + claimed);
        System.out.println("Available     : " + available);
        System.out.println("Claim Rate    : " + roundedPercentage + "%");
    }
}
