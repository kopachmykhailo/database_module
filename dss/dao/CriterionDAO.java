package dss.dao;

import dss.db.DatabaseConnection;
import java.sql.*;

public class CriterionDAO {

    public void add(String name, String type, String description, double weight) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "INSERT INTO criteria(name, type, description, weight) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, type);
        ps.setString(3, description);
        ps.setDouble(4, weight);
        ps.executeUpdate();
        conn.close();
    }

    public void edit(int id, String name, String type, String description, double weight) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE criteria SET name = ?, type = ?, description = ?, weight = ? WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, type);
        ps.setString(3, description);
        ps.setDouble(4, weight);
        ps.setInt(5, id);
        ps.executeUpdate();
        conn.close();
    }
}