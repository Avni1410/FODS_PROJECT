//package src;
import java.io.*;
import java.util.*;
import java.sql.*; // ✅ For JDBC
// Ensure you have DBConnection.java configured with a static getConnection() method.

public class Matcher {
    private Graph graph;
    private RestaurantManager rManager;
    private NGOManager nManager;

    public Matcher(Graph graph, RestaurantManager rManager, NGOManager nManager) {
        this.graph = graph;
        this.rManager = rManager;
        this.nManager = nManager;
    }

    // ✅ Greedy + shortest-path based matching (returns report)
    public String matchFood() {
        Restaurant rTemp = rManager.getHead();
        NGO nTemp = nManager.getHead();

        if (rTemp == null || nTemp == null) {
            System.out.println("⚠️ Add both NGOs and Restaurants first!");
            return "⚠️ Add both NGOs and Restaurants first!\n";
        }

        StringBuilder report = new StringBuilder();
        report.append("==== MATCH REPORT ====\n");
        report.append("Generated on: ").append(new java.util.Date()).append("\n");
        report.append("-----------------------------------------\n");

        boolean matched = false;

        // ✅ For each restaurant, find nearest suitable NGO
        while (rTemp != null) {
            NGO bestMatch = null;
            int shortestDist = Integer.MAX_VALUE;

            nTemp = nManager.getHead();
            while (nTemp != null) {
                // Match by food/focus type and available quantity
                if (rTemp.getFoodType().equalsIgnoreCase(nTemp.getFocusArea())
                        && rTemp.getFoodQuantity() >= nTemp.getRequiredQuantity()) {

                    // ✅ Get distances using Dijkstra
                    Map<String, Integer> distances = graph.dijkstra(rTemp.getLocation());
                    int distance = distances.getOrDefault(nTemp.getLocation(), Integer.MAX_VALUE);

                    if (distance < shortestDist) {
                        shortestDist = distance;
                        bestMatch = nTemp;
                    }
                }
                nTemp = nTemp.next;
            }

            if (bestMatch != null) {
                matched = true;
                report.append("Restaurant: ").append(rTemp.getName())
                        .append(" (").append(rTemp.getLocation()).append(") → NGO: ")
                        .append(bestMatch.getName()).append(" (").append(bestMatch.getLocation()).append(")")
                        .append(" | Distance: ").append(shortestDist).append(" units")
                        .append(" | Quantity Sent: ").append(bestMatch.getRequiredQuantity()).append("\n");

                System.out.println("✅ Matched " + rTemp.getName() + " → " + bestMatch.getName());

                // ✅ Update restaurant stock
                rTemp.setFoodQuantity(rTemp.getFoodQuantity() - bestMatch.getRequiredQuantity());

                // ✅ Save match record in the database
                try (Connection con = DBConnection.getConnection()) {
                    String insert = "INSERT INTO matches (restaurant_name, ngo_name, distance, quantity_sent) VALUES (?, ?, ?, ?)";
                    PreparedStatement ps = con.prepareStatement(insert);
                    ps.setString(1, rTemp.getName());
                    ps.setString(2, bestMatch.getName());
                    ps.setInt(3, shortestDist);
                    ps.setInt(4, bestMatch.getRequiredQuantity());
                    ps.executeUpdate();
                    ps.close();
                    System.out.println("💾 Match saved to database successfully!");
                } catch (SQLException e) {
                    System.out.println("⚠️ Error saving match: " + e.getMessage());
                }
            }

            rTemp = rTemp.next;
        }

        if (!matched) {
            report.append("No matches found.\n");
            System.out.println("❌ No suitable matches found.");
        } else {
            System.out.println("📁 Match report generated successfully!");
        }

        return report.toString(); // ✅ Return for file saving
    }
}
