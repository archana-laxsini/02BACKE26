
/**
 * Represents the common details of a lost or found item.
 * This is an abstract parent class.
 *
 * @author Archana
 * @version 1.0
 */
public abstract class ItemReport {

    private static int nextId = 1001;
    private static int totalReports = 0;

    private final int id;
    private String itemName;
    private String location;
    private String status;

    /**
     * Creates an item report with name and location.
     *
     * @param itemName name of the item
     * @param location location where the item was reported
     */
    public ItemReport(String itemName, String location) {
        this.id = nextId++;
        this.itemName = itemName;
        this.location = location;
        this.status = "AVAILABLE";
        totalReports++;
    }

    /**
     * Creates an item report with the default location.
     *
     * @param itemName name of the item
     */
    public ItemReport(String itemName) {
        this(itemName, "Not specified");
    }

    /**
     * Returns the unique report ID.
     *
     * @return report ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the item name.
     *
     * @return item name
     */
    public String getItemName() {
        return itemName;
    }

    /**
     * Returns the item location.
     *
     * @return location
     */
    public String getLocation() {
        return location;
    }

    /**
     * Returns the current item status.
     *
     * @return item status
     */
    public String getStatus() {
        return status;
    }

    /**
     * Updates the item location.
     *
     * @param location new location
     */
    public void setLocation(String location) {
        this.location = location;
    }

    /**
     * Changes the item status to claimed.
     */
    public void markClaimed() {
        status = "CLAIMED";
    }

    /**
     * Returns the category of the item.
     *
     * @return item category
     */
    public abstract String getType();

    /**
     * Searches for an item using its name.
     *
     * @param name item name
     * @return true if the item name matches
     */
    public boolean search(String name) {
        return itemName.equalsIgnoreCase(name);
    }

    /**
     * Searches for an item using its name and location.
     *
     * @param name item name
     * @param place item location
     * @return true if both values match
     */
    public boolean search(String name, String place) {
        return itemName.equalsIgnoreCase(name)
                && location.equalsIgnoreCase(place);
    }

    /**
     * Returns the total number of reports created.
     *
     * @return total report count
     */
    public static int getTotalReports() {
        return totalReports;
    }

    /**
     * Displays the complete item report.
     */
    public void displayDetails() {

        System.out.println("------------------------------");
        System.out.println("ID       : " + id);
        System.out.println("Type     : " + getType());
        System.out.println("Item     : " + itemName);
        System.out.println("Location : " + location);
        System.out.println("Status   : " + status);
        System.out.println("------------------------------");
    }
}
