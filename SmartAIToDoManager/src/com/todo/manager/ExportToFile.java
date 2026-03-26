package com.todo.manager;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ExportToFile {

    private Connection conn;

    public ExportToFile(Connection conn) {
        this.conn = conn;
    }

    public void exportTasks() {
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM tasks");

            FileWriter writer = new FileWriter("tasks.txt");

            writer.write("==== MY TASK LIST ====\n\n");

            while (rs.next()) {
                writer.write("ID: " + rs.getInt("id") + "\n");
                writer.write("Title: " + rs.getString("title") + "\n");
                writer.write("Description: " + rs.getString("description") + "\n");
                writer.write("Priority: " + rs.getString("priority") + "\n");
                writer.write("Due Date: " + rs.getDate("due_date") + "\n");
                writer.write("Status: " + rs.getString("status") + "\n");
                writer.write("-------------------------\n");
            }

            writer.close();

            System.out.println("\n✅ Tasks exported to tasks.txt");
            System.out.println("📂 File saved in project folder");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}