
/**
 * Represents an item reported as found.
 *
 * @author Archana
 * @version 1.0
 */
public class FoundItem extends ItemReport {

    /**
     * Creates a found item with name and location.
     *
     * @param name item name
     * @param location found location
     */
    public FoundItem(String name, String location) {
        super(name, location);
    }

    /**
     * Creates a found item with default location.
     *
     * @param name item name
     */
    public FoundItem(String name) {
        super(name);
    }

    /**
     * Returns the found item category.
     *
     * @return FOUND ITEM
     */
    @Override
    public String getType() {
        return "FOUND ITEM";
    }

    /**
     * Displays found item details.
     */
    @Override
    public void displayDetails() {
        System.out.println("Report Category: Found");
        super.displayDetails();
    }
}

