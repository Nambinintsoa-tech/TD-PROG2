package services;

import models.*;

import java.time.Instant;
import java.util.List;

public class GradeService {

    public double getExamGrade(Exam exam, Student student, Instant t, List<Grade> allGrades) {
        for (Grade g : allGrades) {
            if (g.getExam().equals(exam) && g.getStudent().equals(student)) {
                return g.getGradeAt(t);
            }
        }
        return 0;
    }

    public double getCourseGrade(Course course, Student student, Instant t, List<Grade> allGrades) {
        double totalWeighted = 0;
        int totalCoeff = 0;

        for (Grade g : allGrades) {
            Exam ex = g.getExam();
            if (ex.getCourse().equals(course) && g.getStudent().equals(student)) {
                double grade = g.getGradeAt(t);
                totalWeighted += grade * ex.getCoefficient();
                totalCoeff += ex.getCoefficient();
            }
        }

        return (totalCoeff == 0) ? 0 : totalWeighted / totalCoeff;
    }
}
