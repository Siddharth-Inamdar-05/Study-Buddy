package com.studybuddy.service;

import com.studybuddy.model.StudySession;
import com.studybuddy.model.Task;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Simple analytics and reporting.
 */
public class AnalyticsService {

    private final SubjectService subjectService;
    private final TaskService taskService;
    private final StudySessionService sessionService;

    public AnalyticsService(SubjectService subjectService, TaskService taskService, StudySessionService sessionService) {
        this.subjectService = subjectService;
        this.taskService = taskService;
        this.sessionService = sessionService;
    }

    public void printTotalTimePerSubject() {
        List<StudySession> sessions = sessionService.getAllSessions();
        Map<String, Double> totals = new HashMap<>();
        for (StudySession s : sessions) {
            totals.put(s.getSubjectName(), totals.getOrDefault(s.getSubjectName(), 0.0) + s.getHours());
        }
        System.out.println("\nTotal time spent per subject:");
        if (totals.isEmpty()) {
            System.out.println("No study sessions logged."); 
        }else {
            for (Map.Entry<String, Double> e : totals.entrySet()) {
                System.out.printf("- %s: %.2f hours%n", e.getKey(), e.getValue());
            }
        }
    }

    public void printTaskSummary() {
        List<Task> tasks = taskService.getAllTasks();
        int total = tasks.size();
        long completed = tasks.stream().filter(t -> "COMPLETED".equals(t.getStatus())).count();
        long inProgress = tasks.stream().filter(t -> "IN_PROGRESS".equals(t.getStatus())).count();
        long pending = tasks.stream().filter(t -> "PENDING".equals(t.getStatus())).count();

        System.out.println("\nTask completion summary:");
        System.out.println("- Total tasks: " + total);
        System.out.println("- Completed: " + completed);
        System.out.println("- In progress: " + inProgress);
        System.out.println("- Pending: " + pending);
    }
}
