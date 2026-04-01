package dss.analytics;

import dss.db.DatabaseConnection;
import java.sql.*;
import java.util.*;

public class DecisionEngine {

    public void calculate() throws Exception {
        Connection conn = DatabaseConnection.getConnection();

        // --- Отримуємо критерії ---
        String critSql = "SELECT * FROM criteria";
        ResultSet critRs = conn.createStatement().executeQuery(critSql);

        Map<Integer, Double> weights = new HashMap<>();
        Map<Integer, String> types = new HashMap<>();
        Map<Integer, String> critNames = new HashMap<>();

        while (critRs.next()) {
            int id = critRs.getInt("id");
            weights.put(id, critRs.getDouble("weight"));
            types.put(id, critRs.getString("type"));
            critNames.put(id, critRs.getString("name"));
        }

        // --- Отримуємо оцінки ---
        String evalSql = "SELECT * FROM evaluations";
        ResultSet evalRs = conn.createStatement().executeQuery(evalSql);

        Map<Integer, Double> scores = new HashMap<>();
        Map<Integer, Map<Integer, Double>> detailed = new HashMap<>();

        while (evalRs.next()) {
            int altId = evalRs.getInt("alternative_id");
            int critId = evalRs.getInt("criterion_id");
            double val = evalRs.getDouble("value");
            if (val == 0) val = 0.0001; // уникаємо ділення на 0

            double weight = weights.get(critId);
            String type = types.get(critId);

            // обробка мінімізації
            if (type.equalsIgnoreCase("minimize")) {
                val = 1.0 / val;
            }

            double contribution = val * weight;

            // сумарна оцінка альтернативи
            scores.put(altId, scores.getOrDefault(altId, 0.0) + contribution);

            // детальний внесок по критеріям
            detailed.putIfAbsent(altId, new HashMap<>());
            detailed.get(altId).put(critId, contribution);
        }

        // --- Отримуємо назви альтернатив ---
        String altSql = "SELECT * FROM alternatives";
        ResultSet altRs = conn.createStatement().executeQuery(altSql);
        Map<Integer, String> altNames = new HashMap<>();
        while (altRs.next()) {
            altNames.put(altRs.getInt("id"), altRs.getString("name"));
        }

        // --- Пояснення результату по кожній альтернативі ---
        System.out.println("\n=== Пояснення результату ===\n");
        for (int altId : scores.keySet()) {
            System.out.println("Альтернатива: " + altNames.get(altId));
            for (int critId : detailed.get(altId).keySet()) {
                System.out.printf("  Критерій '%s' -> внесок: %.4f%n", 
                        critNames.get(critId), detailed.get(altId).get(critId));
            }
            System.out.printf("  Підсумкова оцінка альтернативи: %.4f%n%n", scores.get(altId));
        }

        // --- Сортування та рейтинг ---
        List<Map.Entry<Integer, Double>> ranking = new ArrayList<>(scores.entrySet());
        ranking.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

        System.out.println("=== РЕЙТИНГ АЛЬТЕРНАТИВ ===");
        int pos = 1;
        for (Map.Entry<Integer, Double> e : ranking) {
            System.out.printf("%d. %s -> %.4f%n", pos++, altNames.get(e.getKey()), e.getValue());
        }

        // --- Найкраща альтернатива та пояснення ---
        if (!ranking.isEmpty()) {
            int bestId = ranking.get(0).getKey();
            System.out.println("\nНАЙКРАЩА АЛЬТЕРНАТИВА: " + altNames.get(bestId));
            System.out.println("Ця альтернатива обрана, оскільки має найбільшу сумарну оцінку серед усіх альтернатив.");
        }

        conn.close();
    }
}