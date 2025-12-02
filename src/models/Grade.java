package models;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Grade {
    private Student student;
    private Exam exam;
    private List<GradeHistory> history = new ArrayList<>();

    public Grade(Student student, Exam exam, double initialValue, Instant t) {
        this.student = student;
        this.exam = exam;
        history.add(new GradeHistory(initialValue, t, "Initial grade"));
    }

    public void updateGrade(double newValue, Instant t, String reason) {
        history.add(new GradeHistory(newValue, t, reason));
    }

    public double getGradeAt(Instant t) {
        double last = history.get(0).getValue();
        for (GradeHistory h : history) {
            if (!h.getTimestamp().isAfter(t)) {
                last = h.getValue();
            }
        }
        return last;
    }

    public Exam getExam() { return exam; }
    public Student getStudent() { return student; }
}
