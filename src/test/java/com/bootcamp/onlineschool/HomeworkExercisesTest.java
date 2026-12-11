package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.comparator.StudentEmailDomainComparator;
import com.bootcamp.onlineschool.comparator.StudentGpaNameComparator;
import com.bootcamp.onlineschool.comparator.StudentNameComparator;
import com.bootcamp.onlineschool.model.Course;
import com.bootcamp.onlineschool.model.Student;
import com.bootcamp.onlineschool.model.Teacher;
import com.bootcamp.onlineschool.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class HomeworkExercisesTest {

    private StudentRegistry registry;
    private Student s1;
    private Student s2;
    private Course c1;
    private Course c2;

    @BeforeEach
    void setUp() {
        registry = new StudentRegistry();
        s1 = new Student("STU001", "Alice", "alice@school.edu", 3.8, 20);
        s2 = new Student("STU002", "Bob", "bob@school.edu", 2.9, 22);
        c1 = new Course("CS101", "Java", 3);
        c2 = new Course("CS102", "Data Structures", 4);
    }

    @Test
    void testAgeAndEmailDomainValidation() {
        assertTrue(s1.isValidEmail());
        assertEquals(20, s1.getAge());
        assertThrows(IllegalArgumentException.class, () -> s1.setAge(15));
        assertThrows(IllegalArgumentException.class, () -> s1.setAge(101));

        Student invalidEmailStudent = new Student("STU003", "Omar", "omar@gmail.com");
        assertFalse(invalidEmailStudent.isValidEmail());
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(invalidEmailStudent));
    }

    @Test
    void testCourseEnrollmentAndWeightedGpa() {
        assertTrue(s1.enrollInCourse(c1));
        assertFalse(s1.enrollInCourse(c1)); // منع التكرار
        assertTrue(s1.enrollInCourse(c2));
        assertEquals(7, s1.getTotalCredits());

        Map<Course, String> grades = new HashMap<>();
        grades.put(c1, "A"); // 4.0 * 3 = 12.0
        grades.put(c2, "B"); // 3.0 * 4 = 12.0
        // المجموع الموزون 24.0 على 7 ساعات = 3.4285...
        double gpa = s1.calculateGpa(grades);
        assertEquals(24.0 / 7.0, gpa, 0.0001);
        assertEquals(gpa, s1.getGpa(), 0.0001);

        assertTrue(s1.dropCourse("CS101"));
        assertEquals(4, s1.getTotalCredits());
    }

    @Test
    void testRegistrySearchComparatorsAndStats() {
        registry.addStudent(s1);
        registry.addStudent(s2);

        assertEquals(s1, registry.findStudentByEmail("ALICE@SCHOOL.EDU"));
        assertNull(registry.findStudentByEmail("missing@school.edu"));

        List<Student> filtered = registry.findStudentsByGpaRange(2.5, 4.0);
        assertEquals(2, filtered.size());

        List<Student> byName = registry.getAllStudentsSorted(new StudentNameComparator());
        assertEquals("Alice", byName.get(0).getName());

        List<Student> byGpa = registry.getAllStudentsSorted(new StudentGpaNameComparator());
        assertEquals("STU001", byGpa.get(0).getStudentId());

        List<Student> byDomain = registry.getAllStudentsSorted(new StudentEmailDomainComparator());
        assertEquals(2, byDomain.size());

        Map<String, Integer> dist = registry.getGpaDistribution();
        assertEquals(1, dist.get("A"));
        assertEquals(1, dist.get("B"));

        List<Student> top1 = registry.getTopStudents(1);
        assertEquals(1, top1.size());
        assertEquals("STU001", top1.get(0).getStudentId());

        assertFalse(registry.getStudentsByGpaPercentile(50.0).isEmpty());
    }

    @Test
    void testInheritanceTeacherAndUser() {
        Teacher teacher = new Teacher("TCH001", "Dr. Sami", "sami@school.edu", "CS");
        assertTrue(teacher.assignCourse(c1));
        assertEquals("Teacher", teacher.getRole());
        assertEquals(1, teacher.getCoursesTaught().size());

        User polymorphicUser = teacher;
        assertEquals("Teacher", polymorphicUser.getRole());
    }
}