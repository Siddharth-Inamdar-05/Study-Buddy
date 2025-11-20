package com.studybuddy.service;

import com.studybuddy.model.Task;
import com.studybuddy.storage.FileStorageManager;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TaskService {

    private final List<Task> tasks = new ArrayList<>();
    private final FileStorageManager storage = new FileStorageManager();

    public void load() {
        tasks.clear();
        tasks.addAll(storage.loadTasks());
    }

    public void save() {
        storage.saveTasks(tasks);
    }

    // Create a task and assign incremental id
    public Task createTask(String title, String subjectName, LocalDate dueDate) {
        int nextId = tasks.stream().map(Task::getId).max(Comparator.naturalOrder()).orElse(0) + 1;
        Task t = new Task(nextId, title, subjectName, "PENDING", dueDate);
        tasks.add(t);
        save();
        return t;
    }

    public boolean updateStatus(int id, String status) {
        if (!status.equals("PENDING") && !status.equals("IN_PROGRESS") && !status.equals("COMPLETED")) {
            return false;
        }
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.setStatus(status);
                save();
                return true;
            }
        }
        return false;
    }

    public List<Task> getTasksBySubject(String subjectName) {
        List<Task> out = new ArrayList<>();
        for (Task t : tasks) {
            if (t.getSubjectName().equalsIgnoreCase(subjectName)) {
                out.add(t);
            }
        }
        return out;
    }

    public boolean deleteTask(int id) {
        boolean removed = tasks.removeIf(t -> t.getId() == id);
        if (removed) {
            save();
        }
        return removed;
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }
}
