package com.todo.manager;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskManager {

    private Connection conn;

    public TaskManager() {
        conn = DBConnection.getConnection();
    }

    // ➤ ADD TASK
    public void addTask(Task task) {
        String sql = "INSERT INTO tasks (title, description, priority, due_date, status) VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, task.getTitle());
            pstmt.setString(2, task.getDescription());
            pstmt.setString(3, task.getPriority());
            pstmt.setDate(4, task.getDueDate());
            pstmt.setString(5, task.getStatus());
            pstmt.executeUpdate();
            System.out.println("Task added!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ➤ VIEW TASKS
    public List<Task> getAllTasks() {
        List<Task> tasks = new ArrayList<>();
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM tasks");

            while (rs.next()) {
                Task task = new Task(
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("priority"),
                        rs.getDate("due_date")
                );
                task.setId(rs.getInt("id"));
                task.setStatus(rs.getString("status"));
                tasks.add(task);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tasks;
    }

    // ➤ DELETE TASK
    public void deleteTask(int id) {
        try {
            PreparedStatement pstmt = conn.prepareStatement("DELETE FROM tasks WHERE id=?");
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Task deleted!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 🤖 AI SUGGESTION ENGINE
    public void suggestNextTask() {
        List<Task> tasks = getAllTasks();

        System.out.println("\n==============================");
        System.out.println("🤖 SMART AI SUGGESTION");
        System.out.println("==============================");

        if (tasks.isEmpty()) {
            System.out.println("No tasks found. Add tasks first!");
            return;
        }

        // Priority based AI
        for (Task t : tasks) {
            if (t.getPriority().equalsIgnoreCase("High")) {
                System.out.println("🔥 Do HIGH priority task now:");
                System.out.println("👉 " + t.getTitle());
                return;
            }
        }

        // Deadline based AI
        Task nearest = tasks.get(0);
        for (Task t : tasks) {
            if (t.getDueDate().before(nearest.getDueDate())) {
                nearest = t;
            }
        }

        System.out.println("⏰ Task with nearest deadline:");
        System.out.println("👉 " + nearest.getTitle());
    }

    // 📝 EXPORT TO NOTEPAD
    public void exportTasksToNotepad() {
        try {
            FileWriter writer = new FileWriter("tasks.txt");

            for (Task t : getAllTasks()) {
                writer.write(t.getTitle() + " | " + t.getPriority() + " | " + t.getDueDate() + "\n");
            }

            writer.close();
            System.out.println("Tasks exported to tasks.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}