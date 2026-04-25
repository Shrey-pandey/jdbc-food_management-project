package dao;

import db.DatabaseConnection;
import model.Restaurant;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;

public class RestaurantDAO {

    public void addRestaurant(Restaurant restaurant) {
        try {
            Connection conn = DatabaseConnection.getConnection();

            String query = "INSERT INTO restaurants (name, location) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, restaurant.getName());
            pstmt.setString(2, restaurant.getLocation());

            pstmt.executeUpdate();

            System.out.println("✅ Restaurant Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void viewRestaurants() {
        try {
            Connection conn = DatabaseConnection.getConnection();

            String query = "SELECT * FROM restaurants";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            int count = 1;
            System.out.println("\n--- Restaurant List ---");

            while (rs.next()) {
                System.out.println(
                        count++ + " | ID: " + rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("location")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void updateRestaurant(int id, String newName, String newLocation) {
        try {
            Connection conn = DatabaseConnection.getConnection();

            String query = "UPDATE restaurants SET name = ?, location = ? WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, newName);
            pstmt.setString(2, newLocation);
            pstmt.setInt(3, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Restaurant Updated Successfully!");
            } else {
                System.out.println("❌ Restaurant ID not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteRestaurant(int id) {
        try {
            Connection conn = DatabaseConnection.getConnection();

            String query = "DELETE FROM restaurants WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Restaurant Deleted Successfully!");
            } else {
                System.out.println("❌ Restaurant ID not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}