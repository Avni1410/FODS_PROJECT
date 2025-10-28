

public class Restaurant {
    private String name;
    private String location;
    private int foodQuantity;
    private String foodType;
    Restaurant next; // for linked list connection

    // Constructor
    public Restaurant(String name, String location, int foodQuantity, String foodType) {
        this.name = name;
        this.location = location;
        this.foodQuantity = foodQuantity;
        this.foodType = foodType;
        this.next = null;
    }

    // Getters
    public String getName() { return name; }
    public String getLocation() { return location; }
    public int getFoodQuantity() { return foodQuantity; }
    public String getFoodType() { return foodType; }

    // Setters
    public void setFoodQuantity(int foodQuantity) { this.foodQuantity = foodQuantity; }

    // Display restaurant details
    public void displayRestaurant() {
        System.out.println("Restaurant: " + name);
        System.out.println("Location: " + location);
        System.out.println("Food Type: " + foodType);
        System.out.println("Food Quantity: " + foodQuantity + " units");
        System.out.println("-------------------------------------");
    }
}

