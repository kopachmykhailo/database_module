package dss.dao;

import dss.db.DatabaseConnection;
import java.sql.*;
import java.util.*;

public class EvaluationDAO {

    public void add(int alternativeId, int criterionId, double value) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "INSERT INTO evaluations(alternative_id, criterion_id, value) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, alternativeId);
        ps.setInt(2, criterionId);
        ps.setDouble(3, value);
        ps.executeUpdate();
        conn.close();
    }

    public void edit(int alternativeId, int criterionId, double value) throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE evaluations SET value = ? WHERE alternative_id = ? AND criterion_id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setDouble(1, value);
        ps.setInt(2, alternativeId);
        ps.setInt(3, criterionId);
        ps.executeUpdate();
        conn.close();
    }

    public void showMatrix() throws Exception {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "SELECT a.name AS alternative, c.name AS criterion, e.value " +
                     "FROM evaluations e " +
                     "JOIN alternatives a ON e.alternative_id = a.id " +
                     "JOIN criteria c ON e.criterion_id = c.id " +
                     "ORDER BY a.id, c.id";

        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);

        // Збираємо дані під час одного проходу
        List<String> alternatives = new ArrayList<>();
        List<String> criteria = new ArrayList<>();
        Map<String, Map<String, Double>> matrix = new LinkedHashMap<>();

        while (rs.next()) {
            String alt = rs.getString("alternative");
            String crit = rs.getString("criterion");
            double val = rs.getDouble("value");

            if (!alternatives.contains(alt)) alternatives.add(alt);
            if (!criteria.contains(crit)) criteria.add(crit);

            matrix.putIfAbsent(alt, new HashMap<>());
            matrix.get(alt).put(crit, val);
        }

        // Заголовок
        System.out.print(String.format("%-15s", ""));
        for (String crit : criteria) System.out.print(String.format("%-12s", crit));
        System.out.println();

        // Рядки матриці
        for (String alt : alternatives) {
            System.out.print(String.format("%-15s", alt));
            for (String crit : criteria) {
                Double val = matrix.get(alt).get(crit);
                System.out.print(String.format("%-12s", val != null ? val : "-"));
            }
            System.out.println();
        }

        conn.close();
    }
}