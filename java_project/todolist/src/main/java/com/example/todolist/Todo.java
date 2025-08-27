package com.example.todolist;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity // Tells Spring this class is a database table
public class Todo {

    @Id // Marks this field as the primary key
    @GeneratedValue // The ID will be generated automatically
    private Long id;

    private String task; // The text of our to-do item

    // Getters and Setters - Required for Spring to access the fields
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }
}