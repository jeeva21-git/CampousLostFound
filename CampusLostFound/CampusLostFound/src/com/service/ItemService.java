package com.service;

import com.util.DBConnection;
import java.sql.*;

public class ItemService {

    public void matchLostItems(String keyword) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM items WHERE description LIKE ? AND status='FOUND'";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            System.out.println("Possible Matches:");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("item_id") + " | " +
                        rs.getString("item_name") + " | " +
                        rs.getString("location")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}