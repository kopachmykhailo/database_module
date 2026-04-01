package dss.dao;

import dss.db.DatabaseConnection;
import java.sql.*;

public class AlternativeDAO {

    public void add(String name, String description) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "INSERT INTO alternatives(name, description) VALUES (?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, description);
        ps.executeUpdate();
        conn.close();
    }

    public void edit(int id, String name, String description) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE alternatives SET name = ?, description = ? WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, description);
        ps.setInt(3, id);
        ps.executeUpdate();
        conn.close();
    }
}