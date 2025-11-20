package com.studybuddy.model;

import java.time.LocalDate;

/**
 * A study session log entry.
 */
public class StudySession {

    private String subjectName;
    private LocalDate date;
    private double hours;
    private String note;

    public StudySession(String subjectName, LocalDate date, double hours, String note) {
        this.subjectName = subjectName;
        this.date = date;
        this.hours = hours;
        this.note = note;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getHours() {
        return hours;
    }

    public String getNote() {
        return note;
    }

    @Override
    public String toString() {
        return subjectName + " | " + date + " | " + hours + "h" + (note != null && !note.isEmpty() ? " - " + note : "");
    }
}
