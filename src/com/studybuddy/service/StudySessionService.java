package com.studybuddy.service;

import com.studybuddy.model.StudySession;
import com.studybuddy.storage.FileStorageManager;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudySessionService {

    private final List<StudySession> sessions = new ArrayList<>();
    private final FileStorageManager storage = new FileStorageManager();

    public void load() {
        sessions.clear();
        sessions.addAll(storage.loadSessions());
    }

    public void save() {
        storage.saveSessions(sessions);
    }

    public StudySession addSession(String subjectName, LocalDate date, double hours, String note) {
        StudySession s = new StudySession(subjectName, date, hours, note);
        sessions.add(s);
        save();
        return s;
    }

    public List<StudySession> getSessionsBySubject(String subjectName) {
        List<StudySession> out = new ArrayList<>();
        for (StudySession s : sessions) {
            if (s.getSubjectName().equalsIgnoreCase(subjectName)) {
                out.add(s);
            }
        }
        return out;
    }

    public List<StudySession> getAllSessions() {
        return new ArrayList<>(sessions);
    }
}
