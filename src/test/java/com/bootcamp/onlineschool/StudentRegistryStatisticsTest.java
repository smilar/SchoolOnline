package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class StudentRegistryStatisticsTest {

    private StudentRegistry registry;

    @BeforeEach
    void setUp() {
        registry = new StudentRegistry();
    }

    @Test
    @DisplayName("GPA distribution accurately groups varied GPA spreads")
    void testGetGpaDistributionVariedSpreads() {
        registry.addStudent(new Student("S01", "Amina", "amina@school.edu", 3.9, 20));
        registry.addStudent(new Student("S02", "Bilal", "bilal@school.edu", 3.2, 21));
        registry.addStudent(new Student("S03", "Clara", "clara@school.edu", 2.1, 19));
        registry.addStudent(new Student("S04", "David", "david@school.edu", 1.4, 22));
        registry.addStudent(new Student("S05", "Elena", "elena@school.edu", 0.7, 18));

        Map<String, Integer> dist = registry.getGpaDistribution();

        assertEquals(1, dist.get("A"));
        assertEquals(1, dist.get("B"));
        assertEquals(1, dist.get("C"));
        assertEquals(1, dist.get("D"));
        assertEquals(1, dist.get("F"));
    }

    @Test
    @DisplayName("getTopStudents handles ties, N > size, and N = 0")
    void testGetTopStudentsEdgeCases() {
        Student s1 = new Student("S01", "Zayd", "zayd@school.edu", 3.8, 20);
        Student s2 = new Student("S02", "Adam", "adam@school.edu", 3.8, 21);
        Student s3 = new Student("S03", "Nora", "nora@school.edu", 3.1, 19);

        registry.addStudent(s1);
        registry.addStudent(s2);
        registry.addStudent(s3);

        assertTrue(registry.getTopStudents(0).isEmpty());
        assertTrue(registry.getTopStudents(-2).isEmpty());

        List<Student> top2 = registry.getTopStudents(2);
        assertEquals(2, top2.size());
        assertEquals(s2, top2.get(0)); // Adam before Zayd on tie
        assertEquals(s1, top2.get(1));

        List<Student> all = registry.getTopStudents(10);
        assertEquals(3, all.size());
    }

    @Test
    @DisplayName("getStudentsByGpaPercentile covers 0th, 50th, and 100th percentiles")
    void testGetStudentsByGpaPercentile() {
        registry.addStudent(new Student("S01", "S1", "s1@school.edu", 1.0, 19));
        registry.addStudent(new Student("S02", "S2", "s2@school.edu", 2.0, 20));
        registry.addStudent(new Student("S03", "S3", "s3@school.edu", 3.0, 21));
        registry.addStudent(new Student("S04", "S4", "s4@school.edu", 4.0, 22));

        assertEquals(4, registry.getStudentsByGpaPercentile(0).size());
        assertTrue(registry.getStudentsByGpaPercentile(100).isEmpty());

        List<Student> aboveMedian = registry.getStudentsByGpaPercentile(50);
        assertEquals(2, aboveMedian.size());
        assertEquals(4.0, aboveMedian.get(0).getGpa());
        assertEquals(3.0, aboveMedian.get(1).getGpa());

        assertThrows(IllegalArgumentException.class, () -> registry.getStudentsByGpaPercentile(-1));
        assertThrows(IllegalArgumentException.class, () -> registry.getStudentsByGpaPercentile(101));
    }

    @Test
    @DisplayName("Statistics handle empty registry and single student")
    void testEmptyAndSingleStudent() {
        Map<String, Integer> emptyDist = registry.getGpaDistribution();
        assertEquals(0, emptyDist.get("A"));
        assertTrue(registry.getTopStudents(3).isEmpty());
        assertTrue(registry.getStudentsByGpaPercentile(50).isEmpty());

        Student solo = new Student("S01", "Solo", "solo@school.edu", 3.75, 20);
        registry.addStudent(solo);

        Map<String, Integer> soloDist = registry.getGpaDistribution();
        assertEquals(1, soloDist.get("A"));
        assertEquals(List.of(solo), registry.getTopStudents(1));
        assertTrue(registry.getStudentsByGpaPercentile(100).isEmpty());
    }
}