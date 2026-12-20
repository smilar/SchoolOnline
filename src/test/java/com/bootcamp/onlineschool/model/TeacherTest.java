
package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Teacher Class Tests")
public class TeacherTest {

    @Test
    @DisplayName("Should inherit common fields from User")
    public void testTeacherInheritance() {
        Teacher teacher = new Teacher(
                "TCH001", "John Smith",
                "john@school.edu", "Computer Science"
        );

        assertEquals("TCH001", teacher.getId());
        assertEquals("John Smith", teacher.getName());
        assertEquals("john@school.edu", teacher.getEmail());
        assertEquals("Teacher", teacher.getRole());
        assertEquals("Computer Science", teacher.getDepartment());
    }

    @Test
    @DisplayName("Should support User polymorphism")
    public void testUserPolymorphism() {
        User student = new Student(
                "STU001", "John", "john@school.edu", 20
        );

        User teacher = new Teacher(
                "TCH001", "Smith", "smith@school.edu", "Math"
        );

        assertEquals("Student", student.getRole());
        assertEquals("Teacher", teacher.getRole());
    }

    @Test
    @DisplayName("Should assign courses to teacher")
    public void testAssignCourse() {
        Teacher teacher = new Teacher(
                "TCH001", "John", "john@school.edu", "IT"
        );

        Course course = new Course("CS101", "Java", 3);

        teacher.assignCourse(course);

        assertEquals(1, teacher.getCoursesTaught().size());
        assertTrue(teacher.getCoursesTaught().contains(course));
    }

    @Test
    @DisplayName("Should prevent duplicate course assignment")
    public void testDuplicateCourseAssignment() {
        Teacher teacher = new Teacher(
                "TCH001", "John", "john@school.edu", "IT"
        );

        Course course1 = new Course("CS101", "Java", 3);
        Course course2 = new Course("CS101", "Java", 3);

        teacher.assignCourse(course1);
        teacher.assignCourse(course2);

        assertEquals(1, teacher.getCoursesTaught().size());
    }

    @Test
    @DisplayName("Should remove assigned course")
    public void testRemoveCourse() {
        Teacher teacher = new Teacher(
                "TCH001", "John", "john@school.edu", "IT"
        );

        Course course1 = new Course("CS101", "Java", 3);
        Course course2 = new Course("CS102", "Database", 4);

        teacher.assignCourse(course1);
        teacher.assignCourse(course2);

        teacher.removeCourse("CS101");

        assertEquals(1, teacher.getCoursesTaught().size());
        assertFalse(teacher.getCoursesTaught().contains(course1));
        assertTrue(teacher.getCoursesTaught().contains(course2));
    }

    @Test
    @DisplayName("Should return a copy of taught courses")
    public void testGetCoursesTaughtReturnsCopy() {
        Teacher teacher = new Teacher(
                "TCH001", "John", "john@school.edu", "IT"
        );

        teacher.assignCourse(new Course("CS101", "Java", 3));

        List<Course> courses = teacher.getCoursesTaught();
        courses.clear();

        assertEquals(1, teacher.getCoursesTaught().size());
    }
}
