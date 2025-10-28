//package src;      javac src/*.java   java -cp src Main

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        NGOManager ngoManager = new NGOManager();
        RestaurantManager restaurantManager = new RestaurantManager();
        Graph graph = new Graph();

        // --- Load data from files (Week 5 feature) ---
        loadData(ngoManager, restaurantManager);

        // --- Preload graph with sample data ---
        graph.addEdge("A", "B", 5);
        graph.addEdge("A", "C", 8);
        graph.addEdge("B", "D", 10);
        graph.addEdge("C", "E", 6);
        graph.addEdge("D", "E", 4);

        int choice;
        do {
            System.out.println("\n========== FOOD DISTRIBUTION MANAGEMENT ==========");
            System.out.println("1. Add NGO");
            System.out.println("2. Display NGOs");
            System.out.println("3. Add Restaurant");
            System.out.println("4. Display Restaurants");
            System.out.println("5. Match & Distribute Food (Greedy + Dijkstra)");
            System.out.println("6. Search Restaurant");
            System.out.println("7. Update Restaurant Food Quantity");
            System.out.println("8. Delete Restaurant");
            System.out.println("9. View Location Graph");
            System.out.println("10. Save & Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter NGO Name: ");
                    String nName = sc.nextLine();
                    System.out.print("Enter NGO Location: ");
                    String nLoc = sc.nextLine();
                    System.out.print("Enter Required Quantity: ");
                    int nQty = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Focus/Food Type: ");
                    String nFocus = sc.nextLine();
                    ngoManager.addNGO(nName, nLoc, nQty, nFocus);
                    break;

                case 2:
                    System.out.println("\n=== NGOs List ===");
                    ngoManager.displayAll();
                    break;

                case 3:
                    System.out.print("Enter Restaurant Name: ");
                    String rName = sc.nextLine();
                    System.out.print("Enter Location: ");
                    String rLoc = sc.nextLine();
                    System.out.print("Enter Food Quantity: ");
                    int rQty = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Food Type: ");
                    String rType = sc.nextLine();
                    restaurantManager.addRestaurant(rName, rLoc, rQty, rType);
                    break;

                case 4:
                    System.out.println("\n=== Restaurants List ===");
                    restaurantManager.displayRestaurants();
                    break;

                case 5:
                    System.out.println("\n=== Matching Restaurants with NGOs ===");
                    Matcher matcher = new Matcher(graph, restaurantManager, ngoManager);
                    matcher.matchFood();
                    String report = matcher.matchFood();
                    // Save match report to file
                    saveReport(report);
                    System.out.println("\n✅ Match Report Saved to 'match_report.txt'");
                    break;

                case 6:
                    System.out.print("Enter Restaurant Name to Search: ");
                    String sName = sc.nextLine();
                    Restaurant found = restaurantManager.searchRestaurant(sName);
                    if (found != null)
                        found.displayRestaurant();
                    else
                        System.out.println("❌ Restaurant not found!");
                    break;

                case 7:
                    System.out.print("Enter Restaurant Name to Update: ");
                    String uName = sc.nextLine();
                    System.out.print("Enter New Quantity: ");
                    int uQty = sc.nextInt();
                    sc.nextLine();
                    restaurantManager.updateFoodQuantity(uName, uQty);
                    break;

                case 8:
                    System.out.print("Enter Restaurant Name to Delete: ");
                    String dName = sc.nextLine();
                    restaurantManager.deleteRestaurant(dName);
                    System.out.println("✅ Deleted if found.");
                    break;

                case 9:
                    System.out.println("\n=== Location Graph ===");
                    graph.displayGraph();
                    break;

                case 10:
                    System.out.println("💾 Saving data before exit...");
                    saveData(ngoManager, restaurantManager);
                    System.out.println("✅ Data saved successfully. Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again!");
            }

        } while (choice != 10);

        sc.close();
    }

    // ================= FILE HANDLING METHODS =================

    // Save NGO & Restaurant data to files
    public static void saveData(NGOManager ngoManager, RestaurantManager restaurantManager) {
        try (PrintWriter ngoOut = new PrintWriter("ngos.txt");
             PrintWriter restOut = new PrintWriter("restaurants.txt")) {

            ngoManager.writeToFile(ngoOut);
            restaurantManager.writeToFile(restOut);

        } catch (IOException e) {
            System.out.println("⚠ Error saving data: " + e.getMessage());
        }
    }

    // Load NGO & Restaurant data from files
    public static void loadData(NGOManager ngoManager, RestaurantManager restaurantManager) {
        try (BufferedReader ngoIn = new BufferedReader(new FileReader("ngos.txt"));
             BufferedReader restIn = new BufferedReader(new FileReader("restaurants.txt"))) {

            ngoManager.readFromFile(ngoIn);
            restaurantManager.readFromFile(restIn);

        } catch (FileNotFoundException e) {
            System.out.println("ℹ No saved data found, starting fresh.");
        } catch (IOException e) {
            System.out.println("⚠ Error reading data: " + e.getMessage());
        }
    }

    // Save match report
    public static void saveReport(String report) {
        try (PrintWriter out = new PrintWriter("match_report.txt")) {
            out.println(report);
        } catch (IOException e) {
            System.out.println("⚠ Error saving match report: " + e.getMessage());
        }
    }
}
