package tests;

import models.*;
import services.GradeService;

import org.junit.Test;
import static org.junit.Assert.*;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GradeServiceTest {

    @Test
    public void testExamGrade() {
        Tutor t = new Tutor(1, "Rabeariso", "John", LocalDate.now(), "John@gmail.com", "+261 37 987 00", "parent");
        Student s = new Student(1, "Rakoto", "Jean", LocalDate.now(), "j@j.com", "+261 32 02 584 56", "G1", t);

        Teacher prof = new Teacher(1, "Prof", "Nina", LocalDate.now(), "Nina@gmail.com", "+261 34 584 69", "Prog2");
        Course course = new Course(1, "PROG2", 4, prof);

        Exam exam = new Exam(1, "Partiel 1", course, Instant.now(), 2);

        Grade g = new Grade(s, exam, 12.0, Instant.parse("2025-01-01T10:00:00Z"));
        g.updateGrade(15.0, Instant.parse("2025-01-02T10:00:00Z"), "Correction");

        List<Grade> list = new ArrayList<>();
        list.add(g);

        GradeService service = new GradeService();

        double result = service.getExamGrade(exam, s,
                Instant.parse("2025-01-01T12:00:00Z"), list);

        assertEquals(12.0, result, 0.01);
    }

    @Test
    public void testCourseGrade() {
        Tutor t = new Tutor(1, "Rakotoson", "John", LocalDate.now(), "john@mail.com", "+261 33 00 254 20", "parent");
        Student s = new Student(1, "Rakotoarivelo", "Jean", LocalDate.now(), "Rakotoarivelojean@gmail.com", "123", "G1", t);

        Teacher prof = new Teacher(1, "Prof", "Nina", LocalDate.now(), "nina@gmail.com", "+261  33 548 63", "Prog2");
        Course course = new Course(1, "PROG2", 4, prof);

        Exam exam1 = new Exam(1, "Partiel 1", course,
                Instant.parse("2025-01-10T10:00:00Z"), 2);

        Exam exam2 = new Exam(2, "Partiel 2", course,
                Instant.parse("2025-01-20T10:00:00Z"), 3);

        Grade grade1 = new Grade(s, exam1, 10, Instant.parse("2025-01-10T12:00:00Z"));

        Grade grade2 = new Grade(s, exam2, 15, Instant.parse("2025-01-20T12:00:00Z"));

        List<Grade> list = new ArrayList<>();
        list.add(grade1);
        list.add(grade2);

        GradeService service = new GradeService();

        double result = service.getCourseGrade(
                course,
                s,
                Instant.parse("2025-01-21T00:00:00Z"),
                list
        );

        assertEquals(13.0, result, 0.01);
    }
}

