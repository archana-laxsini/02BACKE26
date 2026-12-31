
/**
 * Represents an item reported as lost.
 *
 * @author Archana
 * @version 1.0
 */
public class LostItem extends ItemReport {

    /**
     * Creates a lost item with name and location.
     *
     * @param name item name
     * @param location lost location
     */
    public LostItem(String name, String location) {
        super(name, location);
    }

    /**
     * Creates a lost item with default location.
     *
     * @param name item name
     */
    public LostItem(String name) {
        super(name);
    }

    /**
     * Returns the lost item category.
     *
     * @return LOST ITEM
     */
    @Override
    public String getType() {
        return "LOST ITEM";
    }

    /**
     * Displays lost item details.
     */
    @Override
    public void displayDetails() {
        System.out.println("Report Category: Lost");
        super.displayDetails();
    }
}

