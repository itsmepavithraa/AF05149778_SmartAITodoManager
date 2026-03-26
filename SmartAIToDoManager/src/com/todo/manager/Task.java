package com.todo.manager;

import java.sql.Date;

public class Task {

    private int id;
    private String title;
    private String description;
    private String priority;
    private Date dueDate;
    private String status;

    public Task(String title, String description, String priority, Date dueDate) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.status = "Pending";
    }

    // getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getPriority() { return priority; }
    public Date getDueDate() { return dueDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}