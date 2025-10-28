//package src;
import java.io.*;
import java.sql.*;

public class NGOManager {
    private NGO head;

    public NGOManager() {
        head = null;
    }

    // Add NGO + Save to DB
    public void addNGO(String name, String location, int reqQty, String focus) {
        NGO newNGO = new NGO(name, location, reqQty, focus);
        if (head == null) {
            head = newNGO;
        } else {
            NGO temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newNGO;
        }

        // Save to MySQL
        try (Connection con = DBConnection.getConnection()) {
            if (con != null) {
                String query = "INSERT INTO ngos (name, location, required_quantity, focus_area) VALUES (?, ?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, name);
                ps.setString(2, location);
                ps.setInt(3, reqQty);
                ps.setString(4, focus);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("⚠️ Error saving NGO to DB: " + e.getMessage());
        }

        System.out.println("✅ NGO added successfully: " + name);
    }

    // Search NGO by name
    public NGO searchByName(String name) {
        NGO temp = head;
        while (temp != null) {
            if (temp.getName().equalsIgnoreCase(name))
                return temp;
            temp = temp.next;
        }
        return null;
    }

    // Delete NGO + DB sync
    public void deleteByName(String name) {
        if (head == null) {
            System.out.println("⚠️ No NGOs available.");
            return;
        }

        if (head.getName().equalsIgnoreCase(name)) {
            head = head.next;
        } else {
            NGO prev = head;
            NGO curr = head.next;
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
                String query = "DELETE FROM ngos WHERE name = ?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, name);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println("⚠️ Error deleting NGO from DB: " + e.getMessage());
        }

        System.out.println("🗑️ Deleted NGO: " + name);
    }

    // Display all NGOs
    public void displayAll() {
        if (head == null) {
            System.out.println("No NGOs available.");
            return;
        }
        NGO temp = head;
        while (temp != null) {
            temp.displayNGO();
            temp = temp.next;
        }
    }

    public NGO getHead() {
        return head;
    }

    // ================= FILE HANDLING =================
    public void writeToFile(PrintWriter out) {
        NGO temp = head;
        while (temp != null) {
            out.println(temp.getName() + "," + temp.getLocation() + "," +
                        temp.getRequiredQuantity() + "," + temp.getFocusArea());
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
                    addNGO(parts[0], parts[1], qty, parts[3]);
                } catch (NumberFormatException e) {
                    System.out.println("⚠ Skipping invalid NGO entry: " + line);
                }
            }
        }
    }
}
