package dao;

import db.DatabaseConnection;
import model.Donation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class DonationDAO {

    public void addDonation(String restaurantName, String ngoName,
                            String foodItem, String quantity, String donationDate) {
        try {
            Connection conn = DatabaseConnection.getConnection();

            // Step 1: Fetch Restaurant ID
            String restaurantQuery = "SELECT id FROM restaurants WHERE name = ?";
            PreparedStatement restaurantStmt = conn.prepareStatement(restaurantQuery);
            restaurantStmt.setString(1, restaurantName);
            ResultSet rsRestaurant = restaurantStmt.executeQuery();

            int restaurantId;

            if (rsRestaurant.next()) {
                restaurantId = rsRestaurant.getInt("id");
            } else {
                System.out.println("❌ Restaurant not found!");
                return;
            }

            // Step 2: Fetch NGO ID
            String ngoQuery = "SELECT id FROM ngos WHERE name = ?";
            PreparedStatement ngoStmt = conn.prepareStatement(ngoQuery);
            ngoStmt.setString(1, ngoName);
            ResultSet rsNgo = ngoStmt.executeQuery();

            int ngoId;

            if (rsNgo.next()) {
                ngoId = rsNgo.getInt("id");
            } else {
                System.out.println("❌ NGO not found!");
                return;
            }

            // Step 3: Insert Donation
            String insertQuery = "INSERT INTO donations (restaurant_id, ngo_id, food_item, quantity, donation_date) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement pstmt = conn.prepareStatement(insertQuery);
            pstmt.setInt(1, restaurantId);
            pstmt.setInt(2, ngoId);
            pstmt.setString(3, foodItem);
            pstmt.setString(4, quantity);
            pstmt.setString(5, donationDate);

            pstmt.executeUpdate();

            System.out.println("✅ Donation Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void viewDonations() {
        try {
            Connection conn = DatabaseConnection.getConnection();

            String query = """
            SELECT 
                d.id,
                r.name AS restaurant_name,
                n.name AS ngo_name,
                d.food_item,
                d.quantity,
                d.donation_date
            FROM donations d
            JOIN restaurants r ON d.restaurant_id = r.id
            JOIN ngos n ON d.ngo_id = n.id
        """;

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            int count = 1;

            System.out.println("\n--- Donation List ---");

            while (rs.next()) {
                System.out.println(
                        count++ +
                                " | ID: " + rs.getInt("id") +
                                " | Restaurant: " + rs.getString("restaurant_name") +
                                " | NGO: " + rs.getString("ngo_name") +
                                " | Food: " + rs.getString("food_item") +
                                " | Quantity: " + rs.getString("quantity") +
                                " | Date: " + rs.getDate("donation_date")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
