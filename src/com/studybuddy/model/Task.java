package com.studybuddy.model;

import java.time.LocalDate;

/**
 * Task model for study tasks.
 */
public class Task {

    private int id;
    private String title;
    private String subjectName;
    private String status; // PENDING / IN_PROGRESS / COMPLETED
    private LocalDate dueDate;

    public Task(int id, String title, String subjectName, String status, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.subjectName = subjectName;
        this.status = status;
        this.dueDate = dueDate;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + title + " (" + subjectName + ") - " + status + (dueDate != null ? " - due: " + dueDate : "");
    }
}
