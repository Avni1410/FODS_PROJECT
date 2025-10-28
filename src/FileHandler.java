//package src;
import java.io.*;
import java.util.*;

public class FileHandler {

    // --- Save all NGOs ---
    public static void saveNGOs(NGOManager ngoManager, String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            NGO temp = ngoManager.getHead();
            while (temp != null) {
                bw.write(temp.getName() + "," + temp.getLocation() + "," +
                         temp.getRequiredQuantity() + "," + temp.getFocusArea());
                bw.newLine();
                temp = temp.next;
            }
            System.out.println("✅ NGO data saved to " + filename);
        } catch (IOException e) {
            System.out.println("❌ Error saving NGO data: " + e.getMessage());
        }
    }

    // --- Load all NGOs ---
    public static void loadNGOs(NGOManager ngoManager, String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    ngoManager.addNGO(parts[0], parts[1], Integer.parseInt(parts[2]), parts[3]);
                }
            }
            System.out.println("✅ NGO data loaded from " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("⚠️ NGO file not found, starting fresh.");
        } catch (IOException e) {
            System.out.println("❌ Error loading NGO data: " + e.getMessage());
        }
    }

    // --- Save all Restaurants ---
    public static void saveRestaurants(RestaurantManager restaurantManager, String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            Restaurant temp = restaurantManager.getHead();
            while (temp != null) {
                bw.write(temp.getName() + "," + temp.getLocation() + "," +
                         temp.getFoodQuantity() + "," + temp.getFoodType());
                bw.newLine();
                temp = temp.next;
            }
            System.out.println("✅ Restaurant data saved to " + filename);
        } catch (IOException e) {
            System.out.println("❌ Error saving Restaurant data: " + e.getMessage());
        }
    }

    // --- Load all Restaurants ---
    public static void loadRestaurants(RestaurantManager restaurantManager, String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    restaurantManager.addRestaurant(parts[0], parts[1],
                            Integer.parseInt(parts[2]), parts[3]);
                }
            }
            System.out.println("✅ Restaurant data loaded from " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("⚠️ Restaurant file not found, starting fresh.");
        } catch (IOException e) {
            System.out.println("❌ Error loading Restaurant data: " + e.getMessage());
        }
    }

    // --- Save Match Report ---
    public static void saveMatchReport(List<String> matches, String filename) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (String match : matches) {
                bw.write(match);
                bw.newLine();
            }
            System.out.println("✅ Match report saved to " + filename);
        } catch (IOException e) {
            System.out.println("❌ Error saving match report: " + e.getMessage());
        }
    }
}
