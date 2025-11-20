package com.studybuddy.model;

/**
 * Subject with a name and weekly target hours.
 */
public class Subject {

    private String name;
    private int targetHoursPerWeek;

    public Subject(String name, int targetHoursPerWeek) {
        this.name = name;
        this.targetHoursPerWeek = targetHoursPerWeek;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTargetHoursPerWeek() {
        return targetHoursPerWeek;
    }

    public void setTargetHoursPerWeek(int targetHoursPerWeek) {
        this.targetHoursPerWeek = targetHoursPerWeek;
    }

    @Override
    public String toString() {
        return name + " (target: " + targetHoursPerWeek + "h/week)";
    }
}
