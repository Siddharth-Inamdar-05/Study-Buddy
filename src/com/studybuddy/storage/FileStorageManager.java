package com.studybuddy.storage;

import com.studybuddy.model.StudySession;
import com.studybuddy.model.Subject;
import com.studybuddy.model.Task;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Simple file-based storage manager. Uses plain text files under data/.
 */
public class FileStorageManager {

    private static final Path DATA_DIR = Paths.get("data");
    private static final Path SUBJECTS_FILE = DATA_DIR.resolve("subjects.txt");
    private static final Path TASKS_FILE = DATA_DIR.resolve("tasks.txt");
    private static final Path SESSIONS_FILE = DATA_DIR.resolve("sessions.txt");

    public FileStorageManager() {
        try {
            if (!Files.exists(DATA_DIR)) {
                Files.createDirectories(DATA_DIR);
            }
            if (!Files.exists(SUBJECTS_FILE)) {
                Files.createFile(SUBJECTS_FILE);
            }
            if (!Files.exists(TASKS_FILE)) {
                Files.createFile(TASKS_FILE);
            }
            if (!Files.exists(SESSIONS_FILE)) {
                Files.createFile(SESSIONS_FILE);
            }
        } catch (IOException e) {
            System.out.println("Warning: could not create data files: " + e.getMessage());
        }
    }

    // Subjects: name|targetHoursPerWeek
    public List<Subject> loadSubjects() {
        List<Subject> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(SUBJECTS_FILE.toFile()))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split("\\|");
                if (parts.length >= 2) {
                    String name = parts[0];
                    int hours = Integer.parseInt(parts[1]);
                    list.add(new Subject(name, hours));
                }
            }
        } catch (IOException e) {
            System.out.println("Failed to load subjects: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Malformed number in subjects file.");
        }
        return list;
    }

    public void saveSubjects(List<Subject> subjects) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(SUBJECTS_FILE.toFile()))) {
            for (Subject s : subjects) {
                bw.write(s.getName() + "|" + s.getTargetHoursPerWeek());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Failed to save subjects: " + e.getMessage());
        }
    }

    // Tasks: id|title|subjectName|status|YYYY-MM-DD
    public List<Task> loadTasks() {
        List<Task> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(TASKS_FILE.toFile()))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split("\\|");
                if (parts.length >= 5) {
                    int id = Integer.parseInt(parts[0]);
                    String title = parts[1];
                    String subjectName = parts[2];
                    String status = parts[3];
                    LocalDate due = null;
                    if (!parts[4].isBlank()) {
                        due = LocalDate.parse(parts[4]);
                    }
                    list.add(new Task(id, title, subjectName, status, due));
                }
            }
        } catch (IOException e) {
            System.out.println("Failed to load tasks: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Malformed number in tasks file.");
        }
        return list;
    }

    public void saveTasks(List<Task> tasks) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TASKS_FILE.toFile()))) {
            for (Task t : tasks) {
                bw.write(t.getId() + "|" + t.getTitle() + "|" + t.getSubjectName() + "|" + t.getStatus() + "|" + (t.getDueDate() != null ? t.getDueDate().toString() : ""));
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Failed to save tasks: " + e.getMessage());
        }
    }

    // Sessions: subjectName|YYYY-MM-DD|hours|note
    public List<StudySession> loadSessions() {
        List<StudySession> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(SESSIONS_FILE.toFile()))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split("\\|");
                if (parts.length >= 4) {
                    String subjectName = parts[0];
                    LocalDate date = LocalDate.parse(parts[1]);
                    double hours = Double.parseDouble(parts[2]);
                    String note = parts[3];
                    list.add(new StudySession(subjectName, date, hours, note));
                }
            }
        } catch (IOException e) {
            System.out.println("Failed to load sessions: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Malformed number in sessions file.");
        }
        return list;
    }

    public void saveSessions(List<StudySession> sessions) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(SESSIONS_FILE.toFile()))) {
            for (StudySession s : sessions) {
                bw.write(s.getSubjectName() + "|" + s.getDate().toString() + "|" + s.getHours() + "|" + (s.getNote() != null ? s.getNote() : ""));
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Failed to save sessions: " + e.getMessage());
        }
    }
}
