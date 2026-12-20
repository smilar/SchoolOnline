
package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.StudentRegistry;
import com.bootcamp.onlineschool.model.Student;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StudentComparatorTest {

    private Student createStudent(
            String id, String name, String email, double gpa) {
        return new Student(id, name, email, gpa, 20);
    }

    @Test
    @DisplayName("Should sort students by name ignoring case")
    public void testStudentNameComparator() {
        Student bob = createStudent("1", "Bob", "bob@school.edu", 3.5);
        Student alice = createStudent("2", "alice", "alice@school.edu", 3.8);
        Student noName = createStudent("3", null, "none@school.edu", 3.0);

        List<Student> students = new ArrayList<>(
                Arrays.asList(bob, noName, null, alice)
        );

        students.sort(new StudentNameComparator());

        assertSame(alice, students.get(0));
        assertSame(bob, students.get(1));
        assertSame(noName, students.get(2));
        assertNull(students.get(3));
    }

    @Test
    @DisplayName("Should sort by GPA descending then name ascending")
    public void testStudentGpaNameComparator() {
        Student lowGpa = createStudent(
                "1", "Charlie", "charlie@school.edu", 3.5
        );

        Student highGpaZoe = createStudent(
                "2", "Zoe", "zoe@school.edu", 3.9
        );

        Student highGpaAlice = createStudent(
                "3", "Alice", "alice@school.edu", 3.9
        );

        List<Student> students = new ArrayList<>(
                Arrays.asList(lowGpa, highGpaZoe, highGpaAlice)
        );

        students.sort(new StudentGpaNameComparator());

        assertSame(highGpaAlice, students.get(0));
        assertSame(highGpaZoe, students.get(1));
        assertSame(lowGpa, students.get(2));
    }

    @Test
    @DisplayName("Should sort by email domain then name")
    public void testStudentEmailDomainComparator() {
        Student beta = createStudent(
                "1", "Anna", "anna@beta.edu", 3.5
        );

        Student alphaZoe = createStudent(
                "2", "Zoe", "zoe@alpha.edu", 3.8
        );

        Student alphaAlice = createStudent(
                "3", "Alice", "alice@alpha.edu", 3.9
        );

        Student invalidEmail = createStudent(
                "4", "Adam", "invalid-email", 3.0
        );

        Student noEmail = createStudent(
                "5", "Mona", null, 3.1
        );

        List<Student> students = new ArrayList<>(
                Arrays.asList(beta, alphaZoe, noEmail,
                        invalidEmail, alphaAlice, null)
        );

        students.sort(new StudentEmailDomainComparator());

        assertSame(alphaAlice, students.get(0));
        assertSame(alphaZoe, students.get(1));
        assertSame(beta, students.get(2));
        assertSame(invalidEmail, students.get(3));
        assertSame(noEmail, students.get(4));
        assertNull(students.get(5));
    }

    @Test
    @DisplayName("Should sort registry using custom comparator")
    public void testGetAllStudentsSorted() {
        StudentRegistry registry = new StudentRegistry();

        Student bob = createStudent(
                "1", "Bob", "bob@school.edu", 3.5
        );

        Student alice = createStudent(
                "2", "Alice", "alice@school.edu", 3.8
        );

        registry.addStudent(bob);
        registry.addStudent(alice);

        List<Student> sorted =
                registry.getAllStudentsSorted(new StudentNameComparator());

        assertEquals(2, sorted.size());
        assertSame(alice, sorted.get(0));
        assertSame(bob, sorted.get(1));
    }

    @Test
    @DisplayName("Should handle empty and single-element registries")
    public void testEmptyAndSingleElementRegistry() {
        StudentRegistry registry = new StudentRegistry();

        assertTrue(
                registry.getAllStudentsSorted(
                        new StudentNameComparator()
                ).isEmpty()
        );

        Student student = createStudent(
                "1", "Alice", "alice@school.edu", 3.8
        );

        registry.addStudent(student);

        List<Student> sorted =
                registry.getAllStudentsSorted(new StudentNameComparator());

        assertEquals(1, sorted.size());
        assertSame(student, sorted.get(0));
    }

    @Test
    @DisplayName("Should reject null comparator")
    public void testNullComparator() {
        StudentRegistry registry = new StudentRegistry();

        assertThrows(
                IllegalArgumentException.class,
                () -> registry.getAllStudentsSorted(null)
        );
    }
}
