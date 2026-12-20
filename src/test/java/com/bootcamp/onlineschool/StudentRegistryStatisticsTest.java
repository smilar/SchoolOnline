
package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class StudentRegistryStatisticsTest {

    private Student createStudent(String id, String name, double gpa) {
        return new Student(id, name, name.toLowerCase() + "@school.edu", gpa, 20);
    }

    @Test
    @DisplayName("Should calculate GPA distribution correctly")
    void testGpaDistribution() {
        StudentRegistry registry = new StudentRegistry();

        registry.addStudent(createStudent("1", "Alice", 3.9));
        registry.addStudent(createStudent("2", "Bob", 3.5));
        registry.addStudent(createStudent("3", "Charlie", 2.5));
        registry.addStudent(createStudent("4", "David", 1.5));
        registry.addStudent(createStudent("5", "Eva", 0.5));

        Map<String, Integer> distribution = registry.getGpaDistribution();

        assertEquals(1, distribution.get("A"));
        assertEquals(1, distribution.get("B"));
        assertEquals(1, distribution.get("C"));
        assertEquals(1, distribution.get("D"));
        assertEquals(1, distribution.get("F"));
    }

    @Test
    @DisplayName("Should include all GPA categories when registry is empty")
    void testEmptyGpaDistribution() {
        StudentRegistry registry = new StudentRegistry();

        Map<String, Integer> distribution = registry.getGpaDistribution();

        assertEquals(0, distribution.get("A"));
        assertEquals(0, distribution.get("B"));
        assertEquals(0, distribution.get("C"));
        assertEquals(0, distribution.get("D"));
        assertEquals(0, distribution.get("F"));
    }

    @Test
    @DisplayName("Should classify students at GPA boundaries correctly")
    void testGpaDistributionBoundaries() {
        StudentRegistry registry = new StudentRegistry();

        registry.addStudent(createStudent("1", "A", 3.7));
        registry.addStudent(createStudent("2", "B", 2.7));
        registry.addStudent(createStudent("3", "C", 1.7));
        registry.addStudent(createStudent("4", "D", 1.0));
        registry.addStudent(createStudent("5", "F", 0.99));

        Map<String, Integer> distribution = registry.getGpaDistribution();

        assertEquals(1, distribution.get("A"));
        assertEquals(1, distribution.get("B"));
        assertEquals(1, distribution.get("C"));
        assertEquals(1, distribution.get("D"));
        assertEquals(1, distribution.get("F"));
    }

    @Test
    @DisplayName("Should return top N students by GPA")
    void testGetTopStudents() {
        StudentRegistry registry = new StudentRegistry();

        Student alice = createStudent("1", "Alice", 3.9);
        Student bob = createStudent("2", "Bob", 3.5);
        Student charlie = createStudent("3", "Charlie", 3.0);

        registry.addStudent(charlie);
        registry.addStudent(alice);
        registry.addStudent(bob);

        List<Student> result = registry.getTopStudents(2);

        assertEquals(2, result.size());
        assertSame(alice, result.get(0));
        assertSame(bob, result.get(1));
    }

    @Test
    @DisplayName("Should include students tied at the cutoff GPA")
    void testTopStudentsWithTies() {
        StudentRegistry registry = new StudentRegistry();

        Student alice = createStudent("1", "Alice", 4.0);
        Student bob = createStudent("2", "Bob", 3.8);
        Student charlie = createStudent("3", "Charlie", 3.8);
        Student david = createStudent("4", "David", 3.5);

        registry.addStudent(alice);
        registry.addStudent(bob);
        registry.addStudent(charlie);
        registry.addStudent(david);

        List<Student> result = registry.getTopStudents(2);

        assertEquals(3, result.size());
        assertSame(alice, result.get(0));
        assertTrue(result.contains(bob));
        assertTrue(result.contains(charlie));
    }

    @Test
    @DisplayName("Should return empty list for non-positive N")
    void testTopStudentsWithNonPositiveN() {
        StudentRegistry registry = new StudentRegistry();

        registry.addStudent(createStudent("1", "Alice", 3.9));

        assertTrue(registry.getTopStudents(0).isEmpty());
        assertTrue(registry.getTopStudents(-1).isEmpty());
    }

    @Test
    @DisplayName("Should return all students when N exceeds registry size")
    void testTopStudentsWithLargeN() {
        StudentRegistry registry = new StudentRegistry();

        registry.addStudent(createStudent("1", "Alice", 3.9));
        registry.addStudent(createStudent("2", "Bob", 3.5));

        assertEquals(2, registry.getTopStudents(10).size());
    }

    @Test
    @DisplayName("Should return students at or above the 50th percentile")
    void testGpaPercentile50() {
        StudentRegistry registry = new StudentRegistry();

        registry.addStudent(createStudent("1", "Alice", 4.0));
        registry.addStudent(createStudent("2", "Bob", 3.0));
        registry.addStudent(createStudent("3", "Charlie", 2.0));
        registry.addStudent(createStudent("4", "David", 1.0));

        List<Student> result = registry.getStudentsByGpaPercentile(50);

        assertEquals(2, result.size());
        assertEquals(4.0, result.get(0).getGpa());
        assertEquals(3.0, result.get(1).getGpa());
    }

    @Test
    @DisplayName("Should return all students at 0th percentile")
    void testGpaPercentileZero() {
        StudentRegistry registry = new StudentRegistry();

        registry.addStudent(createStudent("1", "Alice", 3.9));
        registry.addStudent(createStudent("2", "Bob", 2.5));

        assertEquals(2, registry.getStudentsByGpaPercentile(0).size());
    }

    @Test
    @DisplayName("Should return highest GPA students at 100th percentile")
    void testGpaPercentile100() {
        StudentRegistry registry = new StudentRegistry();

        registry.addStudent(createStudent("1", "Alice", 3.9));
        registry.addStudent(createStudent("2", "Bob", 3.5));
        registry.addStudent(createStudent("3", "Charlie", 3.9));

        List<Student> result = registry.getStudentsByGpaPercentile(100);

        assertEquals(2, result.size());
        assertEquals(3.9, result.get(0).getGpa());
        assertEquals(3.9, result.get(1).getGpa());
    }

    @Test
    @DisplayName("Should return empty list for empty registry percentile")
    void testEmptyRegistryPercentile() {
        StudentRegistry registry = new StudentRegistry();

        assertTrue(registry.getStudentsByGpaPercentile(50).isEmpty());
    }

    @Test
    @DisplayName("Should return the single student for any valid percentile")
    void testSingleStudentPercentile() {
        StudentRegistry registry = new StudentRegistry();

        Student student = createStudent("1", "Alice", 3.5);
        registry.addStudent(student);

        for (double percentile : List.of(0.0, 50.0, 100.0)) {
            List<Student> result =
                    registry.getStudentsByGpaPercentile(percentile);

            assertEquals(1, result.size());
            assertSame(student, result.get(0));
        }
    }


    @Test
    @DisplayName("Should reject percentile outside valid range")
    void testInvalidPercentile() {
        StudentRegistry registry = new StudentRegistry();

        assertThrows(IllegalArgumentException.class,
                () -> registry.getStudentsByGpaPercentile(-1));

        assertThrows(IllegalArgumentException.class,
                () -> registry.getStudentsByGpaPercentile(101));

        assertThrows(IllegalArgumentException.class,
                () -> registry.getStudentsByGpaPercentile(Double.NaN));
    }
}
