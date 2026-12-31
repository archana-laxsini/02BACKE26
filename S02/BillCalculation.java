package S02;
public class BillCalculation {

    public static void main(String[] args) {

        // Food items
        String[] foodItems = {"Pizza", "Burger", "Pasta"};

        // Quantity
        int[] quantity = {2, 3, 1};

        // Price of each item
        int[] price = {200, 100, 150};

        int subtotal = 0;

        // Display bill
        System.out.println("===== FOOD BILL =====");

        for (int i = 0; i < foodItems.length; i++) {

            int total = quantity[i] * price[i];

            System.out.println("Food Item: " + foodItems[i]);
            System.out.println("Quantity: " + quantity[i]);
            System.out.println("Price: " + price[i]);
            System.out.println("Total: " + total);

            subtotal = subtotal + total;

            System.out.println("--------------------");
        }

        // GST calculation
        double gst = subtotal * 18 / 100.0;

        // Service charge calculation
        double serviceCharge = subtotal * 5 / 100.0;

        // Final bill
        double finalAmount = subtotal + gst + serviceCharge;

        System.out.println("Subtotal: " + subtotal);
        System.out.println("GST (18%): " + gst);
        System.out.println("Service Charge (5%): " + serviceCharge);
        System.out.println("Final Amount: " + finalAmount);

        System.out.println("====================");
        System.out.println("Thank You!");
    }
}

