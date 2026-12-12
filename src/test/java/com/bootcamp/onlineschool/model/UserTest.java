package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("User Hierarchy Tests")
public class UserTest {

    private final Student student = new Student("ID001", "Alice", "alice@school.edu", 20);
    private final Teacher teacher = new Teacher("ID002", "Dr. Smith", "smith@school.edu", "Math");

    @Test
    @DisplayName("Students and teachers should be Users")
    public void testInheritance() {
        assertTrue(student instanceof User);
        assertTrue(teacher instanceof User);
    }

    @Test
    @DisplayName("getRole should dispatch to the right subclass")
    public void testPolymorphicRole() {
        List<User> users = List.of(student, teacher);

        assertEquals("Student", users.get(0).getRole());
        assertEquals("Teacher", users.get(1).getRole());
    }

    @Test
    @DisplayName("Inherited getters and setters should work on both subclasses")
    public void testInheritedBehavior() {
        User[] users = { student, teacher };
        for (User u : users) {
            u.setName("Renamed");
            u.setEmail("renamed@school.edu");
            assertEquals("Renamed", u.getName());
            assertEquals("renamed@school.edu", u.getEmail());
        }
    }

    @Test
    @DisplayName("toString should use the subclass role")
    public void testPolymorphicToString() {
        User u = teacher;
        assertTrue(u.toString().startsWith("Teacher{"));
        assertTrue(((User) student).toString().startsWith("Student{"));
    }

    @Test
    @DisplayName("Equality should be by ID and same class")
    public void testEquality() {
        Student sameId = new Student("ID001", "Other", "other@school.edu", 30);
        Teacher teacherSameId = new Teacher("ID001", "Dr. X", "x@school.edu", "Art");

        assertEquals(student, sameId);
        assertEquals(student.hashCode(), sameId.hashCode());
        assertNotEquals(student, teacherSameId); // same ID, different class
        assertNotEquals(student, teacher);
    }

    @Test
    @DisplayName("Student and Teacher keep their own functionality")
    public void testSubclassSpecificFeatures() {
        student.enrollInCourse(new Course("CS101", "Intro to Java", 3));
        teacher.assignCourse(new Course("MA201", "Calculus", 4));

        assertEquals(3, student.getTotalCredits());
        assertEquals("Math", teacher.getDepartment());
    }
}