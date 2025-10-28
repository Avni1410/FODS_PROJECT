//package src;
import java.io.*;
import java.sql.*;

public class RestaurantManager {
    private Restaurant head;

    // Add restaurant at the end + save to DB
    public void addRestaurant(String name, String location, int foodQuantity, String foodType) {
        Restaurant newRestaurant = new Restaurant(name, location, foodQuantity, foodType);
        if (head == null) {
            head = newRestaurant;
        } else {
            Restaurant temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newRestaurant;
        }

        // Save to database
        try (Connection con = DBConnection.getConnection()) {
            if (con != null) {
                String query = "INSERT INTO restaurants (name, location, food_quantity, food_type) VALUES (?, ?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, name);
                ps.setString(2, location);
                ps.setInt(3, foodQuantity);
                ps.setString(4, foodType);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("⚠️ Error saving restaurant to DB: " + e.getMessage());
        }

        System.out.println("✅ Restaurant added successfully: " + name);
    }

    // Display all restaurants
    public void displayRestaurants() {
        if (head == null) {
            System.out.println("No restaurants available.");
            return;
        }
        Restaurant temp = head;
        while (temp != null) {
            temp.displayRestaurant();
            temp = temp.next;
        }
    }

    // Search by name
    public Restaurant searchRestaurant(String name) {
        Restaurant temp = head;
        while (temp != null) {
            if (temp.getName().equalsIgnoreCase(name))
                return temp;
            temp = temp.next;
        }
        return null;
    }

    // Update food quantity + DB sync
    public void updateFoodQuantity(String name, int newQuantity) {
        Restaurant restaurant = searchRestaurant(name);
        if (restaurant != null) {
            restaurant.setFoodQuantity(newQuantity);

            try (Connection con = DBConnection.getConnection()) {
                if (con != null) {
                    String query = "UPDATE restaurants SET food_quantity = ? WHERE name = ?";
                    PreparedStatement ps = con.prepareStatement(query);
                    ps.setInt(1, newQuantity);
                    ps.setString(2, name);
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                System.out.println("⚠️ Error updating restaurant in DB: " + e.getMessage());
            }

            System.out.println("✅ Food quantity updated successfully!");
        } else {
            System.out.println("Restaurant not found.");
        }
    }

    // Delete restaurant + DB sync
    public void deleteRestaurant(String name) {
        if (head == null)
            return;

        if (head.getName().equalsIgnoreCase(name)) {
            head = head.next;
        } else {
            Restaurant prev = head;
            Restaurant curr = head.next;
            while (curr != null) {
                if (curr.getName().equalsIgnoreCase(name)) {
                    prev.next = curr.next;
                    break;
                }
                prev = curr;
                curr = curr.next;
            }
        }

        // Delete from DB
        try (Connection con = DBConnection.getConnection()) {
            if (con != null) {
                String query = "DELETE FROM restaurants WHERE name = ?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, name);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("⚠️ Error deleting restaurant from DB: " + e.getMessage());
        }
    }

    public Restaurant getHead() {
        return head;
    }

    public void setHead(Restaurant head) {
        this.head = head;
    }

    // ================= FILE HANDLING =================
    public void writeToFile(PrintWriter out) {
        Restaurant temp = head;
        while (temp != null) {
            out.println(temp.getName() + "," + temp.getLocation() + "," +
                        temp.getFoodQuantity() + "," + temp.getFoodType());
            temp = temp.next;
        }
    }

    public void readFromFile(BufferedReader in) throws IOException {
        String line;
        while ((line = in.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length == 4) {
                try {
                    int qty = Integer.parseInt(parts[2]);
                    addRestaurant(parts[0], parts[1], qty, parts[3]);
                } catch (NumberFormatException e) {
                    System.out.println("⚠ Skipping invalid Restaurant entry: " + line);
                }
            }
        }
    }
}
