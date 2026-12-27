package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Teacher and User Inheritance Tests")
public class TeacherTest {

    @Test
    @DisplayName("Should demonstrate polymorphism with User references")
    public void testUserPolymorphism() {
        User student = new Student("S001", "Alice", "alice@school.edu", 3.8, 20);
        User teacher = new Teacher("T001", "Dr. Bob", "bob@school.edu", "Computer Science");

        List<User> users = List.of(student, teacher);

        assertEquals("Student", users.get(0).getRole());
        assertEquals("Teacher", users.get(1).getRole());
        assertEquals("Alice", users.get(0).getName());
        assertEquals("Dr. Bob", users.get(1).getName());
    }

    @Test
    @DisplayName("Should assign and remove courses for a teacher")
    public void testTeacherCourseManagement() {
        Teacher teacher = new Teacher("T001", "Dr. Bob", "bob@school.edu", "Computer Science");
        Course javaCourse = new Course("CS101", "Java", 3);
        Course dbCourse = new Course("CS102", "Databases", 4);

        teacher.assignCourse(javaCourse);
        teacher.assignCourse(dbCourse);
        teacher.assignCourse(new Course("CS101", "Java Copy", 3)); // duplicate

        assertEquals(2, teacher.getCoursesTaught().size());
        assertTrue(teacher.removeCourse("cs101"));
        assertEquals(1, teacher.getCoursesTaught().size());
        assertFalse(teacher.removeCourse("CS999"));
    }

    @Test
    @DisplayName("Should inherit equals and hashCode behavior from User")
    public void testInheritanceBehavior() {
        Teacher t1 = new Teacher("T001", "Dr. Bob", "bob@school.edu", "CS");
        Teacher t2 = new Teacher("T001", "Dr. Robert", "robert@school.edu", "Math");
        Student s1 = new Student("T001", "Same ID Student", "s@school.edu");

        assertEquals(t1, t2);
        assertEquals(t1.hashCode(), t2.hashCode());
        assertNotEquals(t1, s1); // different classes due to getClass() check
        assertInstanceOf(User.class, t1);
        assertInstanceOf(User.class, s1);
    }
}