package dao;

import db.DatabaseConnection;
import model.NGO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;

public class NGODAO {

    public void addNGO(NGO ngo) {
        try {
            Connection conn = DatabaseConnection.getConnection();

            String query = "INSERT INTO ngos (name, city) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(query);

            pstmt.setString(1, ngo.getName());
            pstmt.setString(2, ngo.getCity());

            pstmt.executeUpdate();

            System.out.println("✅ NGO Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void viewNGOs() {
        try {
            Connection conn = DatabaseConnection.getConnection();

            String query = "SELECT * FROM ngos";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            int count = 1;
            System.out.println("\n--- NGO List ---");

            while (rs.next()) {
                System.out.println(
                        count++ + " | ID: " + rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("city")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
