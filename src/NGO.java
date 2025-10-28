
public class NGO {
    private String name;
    private String location;
    private int requiredQuantity;
    private String focusArea;
    NGO next; // for linked list connection

    // Constructor
    public NGO(String name, String location, int requiredQuantity, String focusArea) {
        this.name = name;
        this.location = location;
        this.requiredQuantity = requiredQuantity;
        this.focusArea = focusArea;
        this.next = null;
    }

    // Getters
    public String getName() { return name; }
    public String getLocation() { return location; }
    public int getRequiredQuantity() { return requiredQuantity; }
    public String getFocusArea() { return focusArea; }

    // Setters
    public void setRequiredQuantity(int requiredQuantity) { this.requiredQuantity = requiredQuantity; }

    // Display NGO details
    public void displayNGO() {
        System.out.println("NGO: " + name);
        System.out.println("Location: " + location);
        System.out.println("Focus Area: " + focusArea);
        System.out.println("Required Quantity: " + requiredQuantity + " units");
        System.out.println("-------------------------------------");
    }
}
