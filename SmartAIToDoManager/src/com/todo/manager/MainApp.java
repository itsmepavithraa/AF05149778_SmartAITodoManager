package com.todo.manager;

import java.sql.Date;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        TaskManager manager = new TaskManager();
        Scanner sc = new Scanner(System.in);

        System.out.println("===== SMART AI TO-DO MANAGER =====");

        while (true) {

            System.out.println("\n1 Add Task");
            System.out.println("2 View Tasks");
            System.out.println("3 Delete Task");
            System.out.println("4 AI Suggest Task");
            System.out.println("5 Export to Notepad");
            System.out.println("0 Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();   // consume enter key

            // ➤ ADD TASK
            if (choice == 1) {
                System.out.print("Title: ");
                String title = sc.nextLine();

                System.out.print("Description: ");
                String desc = sc.nextLine();

                System.out.print("Priority (High/Medium/Low): ");
                String priority = sc.nextLine();

                System.out.print("Due date (YYYY-MM-DD): ");
                Date date = Date.valueOf(sc.nextLine());

                manager.addTask(new Task(title, desc, priority, date));
            }

            // ➤ VIEW TASKS
            else if (choice == 2) {
                System.out.println("\n----- TASK LIST -----");
                for (Task t : manager.getAllTasks()) {
                    System.out.println(
                            t.getId() + " | " +
                            t.getTitle() + " | " +
                            t.getPriority() + " | " +
                            t.getDueDate()
                    );
                }
            }

            // ➤ DELETE TASK
            else if (choice == 3) {
                System.out.print("Enter Task ID to delete: ");
                int id = sc.nextInt();
                manager.deleteTask(id);
            }

            // 🤖 AI SUGGESTION
            else if (choice == 4) {
                manager.suggestNextTask();
            }

            // 📝 EXPORT
            else if (choice == 5) {
                manager.exportTasksToNotepad();
            }

            // ❌ EXIT
            else if (choice == 0) {
                System.out.println("Exiting App...");
                break;
            }

            else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        sc.close();
    }
}