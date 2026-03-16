package com.dao;

import com.util.DBConnection;
import com.model.Item;

import java.sql.*;

public class ItemDAO {

    public void reportItem(Item item) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO items(item_name,description,location,status,user_id) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, item.getItemName());
            ps.setString(2, item.getDescription());
            ps.setString(3, item.getLocation());
            ps.setString(4, item.getStatus());
            ps.setInt(5, item.getUserId());

            ps.executeUpdate();

            System.out.println("Item reported successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewItems(String status) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM items WHERE status=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, status);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("item_id") + " | " +
                        rs.getString("item_name") + " | " +
                        rs.getString("description") + " | " +
                        rs.getString("location")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}