package com.studybuddy.service;

import com.studybuddy.model.Subject;
import com.studybuddy.storage.FileStorageManager;
import java.util.ArrayList;
import java.util.List;

public class SubjectService {

    private final List<Subject> subjects = new ArrayList<>();
    private final FileStorageManager storage = new FileStorageManager();

    public void load() {
        subjects.clear();
        subjects.addAll(storage.loadSubjects());
    }

    public void save() {
        storage.saveSubjects(subjects);
    }

    public void addSubject(Subject s) {
        subjects.add(s);
        save();
    }

    public boolean removeSubject(String name) {
        boolean removed = subjects.removeIf(s -> s.getName().equalsIgnoreCase(name));
        if (removed) {
            save();
        }
        return removed;
    }

    public List<Subject> getAllSubjects() {
        return new ArrayList<>(subjects);
    }

    public Subject findByName(String name) {
        return subjects.stream().filter(s -> s.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
}
