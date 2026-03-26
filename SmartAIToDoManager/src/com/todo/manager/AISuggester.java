package com.todo.manager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AISuggester {

    public static void suggestTask(Connection conn) {

        try {

            String sql =
            "SELECT * FROM tasks " +
            "WHERE status='Pending' " +
            "ORDER BY " +
            "CASE priority " +
            "   WHEN 'High' THEN 1 " +
            "   WHEN 'Medium' THEN 2 " +
            "   WHEN 'Low' THEN 3 " +
            "END, due_date ASC " +
            "LIMIT 1";

            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("\n==============================");
            System.out.println("🤖 SMART AI SUGGESTION");
            System.out.println("==============================");

            if (rs.next()) {
                System.out.println("🔥 Most urgent task to do now:");
                System.out.println("👉 " + rs.getString("title"));
                System.out.println("📅 Due Date: " + rs.getDate("due_date"));
                System.out.println("⚡ Priority: " + rs.getString("priority"));
            } else {
                System.out.println("🎉 No pending tasks! Relax.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}