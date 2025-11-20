package com.studybuddy.ui;

import com.studybuddy.model.StudySession;
import com.studybuddy.model.Subject;
import com.studybuddy.model.Task;
import com.studybuddy.service.StudySessionService;
import com.studybuddy.service.SubjectService;
import com.studybuddy.service.TaskService;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Console main menu and interaction handling.
 */
@SuppressWarnings("all")
public class MainMenu {

    private final Scanner scanner = new Scanner(System.in);

    // Safe reader that returns null on EOF so the program can exit cleanly.
    private String readLine() {
        try {
            if (!scanner.hasNextLine()) {
                return null;
            }
            return scanner.nextLine();
        } catch (Exception e) {
            return null;
        }
    }

    // Read next non-empty line (skip blank lines). Returns null on EOF.
    private String readNextNonEmpty() {
        String line;
        while (true) {
            line = readLine();
            if (line == null) {
                return null;
            }
            if (!line.trim().isEmpty()) {
                return line;
            }
        }
    }

    // Read next token (skips whitespace/newlines). Returns null on EOF.
    private String readMenuToken() {
        try {
            if (!scanner.hasNext()) {
                return null;
            }
            String token = scanner.next();
            // consume the rest of the line to keep subsequent nextLine() calls predictable
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }
            return token;
        } catch (Exception e) {
            return null;
        }
    }

    // Parse first integer found in the line. throws NumberFormatException if none found.
    private int parseIntFromLine(String line) throws NumberFormatException {
        if (line == null) {
            throw new NumberFormatException("null");
        }
        StringBuilder digits = new StringBuilder();
        boolean found = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if ((c >= '0' && c <= '9') || (c == '-' && !found)) {
                digits.append(c);
                found = true;
            } else if (found) {
                break;
            }
        }
        if (!found) {
            throw new NumberFormatException("No integer found");
        }
        return Integer.parseInt(digits.toString());
    }
    private final SubjectService subjectService = new SubjectService();
    private final TaskService taskService = new TaskService();
    private final StudySessionService sessionService = new StudySessionService();

    public void start() {
        // load data from files
        subjectService.load();
        taskService.load();
        sessionService.load();
        boolean exit = false;
        while (!exit) {
            System.out.println("\n===== StudyBuddy Main Menu =====");
            System.out.println("1. Manage Subjects");
            System.out.println("2. Manage Tasks");
            System.out.println("3. Study Sessions");
            System.out.println("4. View Progress");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            String token = readMenuToken();
            if (token == null) {
                break; // EOF -> exit
            }
            int choice;
            try {
                choice = Integer.parseInt(token.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid option. Please enter a number between 1 and 5.");
                continue;
            }

            switch (choice) {
                case 1:
                    manageSubjectsMenu();
                    break;
                case 2:
                    manageTasksMenu();
                    break;
                case 3:
                    manageSessionsMenu();
                    break;
                case 4:
                    viewProgressFlow();
                    break;
                case 5:
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid option. Please enter a number between 1 and 5.");
            }
        }

        // save before exiting
        subjectService.save();
        taskService.save();
        sessionService.save();
        System.out.println("Goodbye!");
    }

    // Subjects menu
    private void manageSubjectsMenu() {
        while (true) {
            System.out.println("\n--- Subject Management ---");
            System.out.println("1. Add Subject");
            System.out.println("2. View Subjects");
            System.out.println("3. Delete Subject");
            System.out.println("4. Back");
            System.out.print("Choose an option: ");

            String token = readMenuToken();
            if (token == null) {
                return;
            }
            int opt;
            try {
                opt = Integer.parseInt(token.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid option.");
                continue;
            }

            switch (opt) {
                case 1:
                    addSubject();
                    break;
                case 2:
                    listSubjects();
                    break;
                case 3:
                    deleteSubject();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void addSubject() {
        System.out.print("Subject name: ");
        String name = readLine();
        if (name == null) {
            return;

        }
        name = name.trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        System.out.print("Target hours per week (integer): ");
        String hoursLine = readLine();
        if (hoursLine == null) {
            return;
        }
        try {
            int hours = Integer.parseInt(hoursLine.trim());
            subjectService.addSubject(new Subject(name, hours));
            System.out.println("Subject added.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        }
    }

    private void listSubjects() {
        List<Subject> list = subjectService.getAllSubjects();
        if (list.isEmpty()) {
            System.out.println("No subjects found.");
            return;
        }
        System.out.println("Subjects:");
        for (Subject s : list) {
            System.out.println("- " + s);

        }
    }

    private void deleteSubject() {
        System.out.print("Subject name to delete: ");
        String name = readLine();
        if (name == null) {
            return;

        }
        name = name.trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        boolean removed = subjectService.removeSubject(name);
        System.out.println(removed ? "Subject deleted." : "Subject not found.");
    }

    private void manageTasksMenu() {
        while (true) {
            System.out.println("\n--- Task Management ---");
            System.out.println("1. Add Task");
            System.out.println("2. Update Task Status");
            System.out.println("3. View Tasks by Subject");
            System.out.println("4. Delete Task");
            System.out.println("5. Back");
            System.out.print("Choose an option: ");

            String token = readMenuToken();
            if (token == null) {
                return;
            }
            int opt;
            try {
                opt = Integer.parseInt(token.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid option.");
                continue;
            }

            switch (opt) {
                case 1:
                    addTask();
                    break;
                case 2:
                    updateTaskStatus();
                    break;
                case 3:
                    viewTasksBySubject();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void manageSessionsMenu() {
        while (true) {
            System.out.println("\n--- Study Session ---");
            System.out.println("1. Add Session");
            System.out.println("2. View Sessions by Subject");
            System.out.println("3. Back");
            System.out.print("Choose an option: ");

            String token = readMenuToken();
            if (token == null) {
                return;
            }
            int opt;
            try {
                opt = Integer.parseInt(token.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid option.");
                continue;
            }

            switch (opt) {
                case 1:
                    addSession();
                    break;
                case 2:
                    viewSessionsBySubject();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void addTask() {
        System.out.print("Task title: ");
        String title = readLine();
        if (title == null) {
            return;
        }
        title = title.trim();
        System.out.print("Subject name: ");
        String subjectName = readLine();
        if (subjectName == null) {
            return;
        }
        subjectName = subjectName.trim();
        System.out.print("Due date (YYYY-MM-DD) or leave empty: ");
        String dateStr = readLine();
        if (dateStr == null) {
            dateStr = "";
        }
        dateStr = dateStr.trim();
        LocalDate due = null;
        if (!dateStr.isEmpty()) {
            try {
                due = LocalDate.parse(dateStr);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Task not added.");
                return;
            }
        }
        Task t = taskService.createTask(title, subjectName, due);
        System.out.println("Task added with id: " + t.getId());
    }

    private void updateTaskStatus() {
        System.out.print("Task id: ");
        try {
            String idline = readLine();
            if (idline == null) {
                return;
            }
            int id = Integer.parseInt(idline.trim());
            System.out.print("New status (PENDING / IN_PROGRESS / COMPLETED): ");
            String status = readLine();
            if (status == null) {
                return;
            }
            status = status.trim().toUpperCase();
            boolean ok = taskService.updateStatus(id, status);
            System.out.println(ok ? "Task updated." : "Task not found or invalid status.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid id.");
        }
    }

    private void viewTasksBySubject() {
        System.out.print("Subject name: ");
        String name = readLine();
        if (name == null) {
            return;
        }
        name = name.trim();
        List<Task> tasks = taskService.getTasksBySubject(name);
        if (tasks.isEmpty()) {
            System.out.println("No tasks for this subject.");
            return;
        }
        System.out.println("Tasks for " + name + ":");
        for (Task t : tasks) {
            System.out.println(t);
        }
    }

    private void deleteTask() {
        System.out.print("Task id to delete: ");
        try {
            String idline = readLine();
            if (idline == null) {
                return;
            }
            int id = Integer.parseInt(idline.trim());
            boolean ok = taskService.deleteTask(id);
            System.out.println(ok ? "Task deleted." : "Task not found.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid id.");
        }
    }

    private void addSession() {
        System.out.print("Subject name: ");
        String subject = readLine();
        if (subject == null) {
            return;
        }
        subject = subject.trim();
        System.out.print("Date (YYYY-MM-DD) or leave empty for today: ");
        String dateStr = readLine();
        if (dateStr == null) {
            dateStr = "";
        }
        dateStr = dateStr.trim();
        LocalDate date = LocalDate.now();
        if (!dateStr.isEmpty()) {
            try {
                date = LocalDate.parse(dateStr);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format.");
                return;
            }
        }
        System.out.print("Hours spent (e.g., 1.5): ");
        try {
            String hline = readLine();
            if (hline == null) {
                return;
            }
            double hours = Double.parseDouble(hline.trim());
            System.out.print("Note (optional): ");
            String note = readLine();
            if (note == null) {
                note = "";
            }
            note = note.trim();
            StudySession s = sessionService.addSession(subject, date, hours, note);
            System.out.println("Session logged: " + s);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number for hours.");
        }
    }

    private void viewSessionsBySubject() {
        System.out.print("Subject name: ");
        String name = readLine();
        if (name == null) {
            return;

        }
        name = name.trim();
        List<StudySession> sessions = sessionService.getSessionsBySubject(name);
        if (sessions.isEmpty()) {
            System.out.println("No sessions for this subject.");
            return;
        }
        System.out.println("Sessions for " + name + ":");
        for (StudySession s : sessions) {
            System.out.println(s);
        }
    }

    // View progress for a specific subject
    private void viewProgressFlow() {
        System.out.print("Subject name for progress (leave empty for all): ");
        String name = readLine();
        if (name == null) {
            return;
        }
        name = name.trim();

        // total time
        double total = 0.0;
        if (name.isEmpty()) {
            // all subjects
            List<StudySession> all = sessionService.getAllSessions();
            for (StudySession s : all) {
                total += s.getHours();
            }
            System.out.printf("Total time across all subjects: %.2f hours%n", total);
        } else {
            List<StudySession> sessions = sessionService.getSessionsBySubject(name);
            for (StudySession s : sessions) {
                total += s.getHours();
            }
            System.out.printf("Total time for %s: %.2f hours%n", name, total);

            // task summary for that subject
            List<Task> tasks = taskService.getTasksBySubject(name);
            int totalTasks = tasks.size();
            long completed = tasks.stream().filter(t -> "COMPLETED".equals(t.getStatus())).count();
            long inProgress = tasks.stream().filter(t -> "IN_PROGRESS".equals(t.getStatus())).count();
            long pending = tasks.stream().filter(t -> "PENDING".equals(t.getStatus())).count();
            System.out.println("Task summary for " + name + ":");
            System.out.println("- Total tasks: " + totalTasks);
            System.out.println("- Completed: " + completed);
            System.out.println("- In progress: " + inProgress);
            System.out.println("- Pending: " + pending);
        }
    }
}
