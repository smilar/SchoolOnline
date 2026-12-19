package com.bootcamp.onlineschool.service;

import com.bootcamp.onlineschool.TeacherRegistry;
import com.bootcamp.onlineschool.model.Teacher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Spring Boot integration tests for TeacherService.
 */
@SpringBootTest
@DisplayName("TeacherService Tests")
public class TeacherServiceTest {

    @Autowired
    private TeacherService teacherService;

    @Autowired
    private TeacherRegistry teacherRegistry;

    @BeforeEach
    void setUp() {
        teacherRegistry.clear();
    }

    @Test
    @DisplayName("Should add teacher successfully")
    void testAddTeacher() {
        Teacher teacher = new Teacher("T001", "Dr. Sarah Ahmed", "sarah@school.edu", "Computer Science", 8);

        teacherService.addTeacher(teacher);

        assertEquals(1, teacherService.getTotalTeachers());
        assertEquals("Dr. Sarah Ahmed", teacherService.findTeacherById("T001").getName());
    }

    @Test
    @DisplayName("Should throw exception when adding null teacher")
    void testAddNullTeacher() {
        assertThrows(IllegalArgumentException.class, () -> teacherService.addTeacher(null));
        assertEquals(0, teacherService.getTotalTeachers());
    }

    @Test
    @DisplayName("Should find teacher by ID")
    void testFindTeacherById() {
        teacherService.addTeacher(new Teacher("T002", "Prof. Omar Ali", "omar@school.edu", "Mathematics", 12));

        Teacher found = teacherService.findTeacherById("T002");

        assertAll("Verify teacher fields",
                () -> assertNotNull(found),
                () -> assertEquals("Prof. Omar Ali", found.getName()),
                () -> assertEquals("Mathematics", found.getDepartment()),
                () -> assertEquals(12, found.getYearsOfExperience())
        );
    }

    @Test
    @DisplayName("Should throw TeacherNotFoundException when teacher ID does not exist")
    void testFindNonExistentTeacher() {
        assertThrows(TeacherService.TeacherNotFoundException.class,
                () -> teacherService.findTeacherById("T999"));
    }

    @Test
    @DisplayName("Should throw TeacherNotFoundException when teacher ID is blank or null")
    void testFindTeacherWithBlankId() {
        assertAll("Verify blank and null ID lookup",
                () -> assertThrows(TeacherService.TeacherNotFoundException.class,
                        () -> teacherService.findTeacherById(null)),
                () -> assertThrows(TeacherService.TeacherNotFoundException.class,
                        () -> teacherService.findTeacherById("   "))
        );
    }

    @Test
    @DisplayName("Should return all registered teachers")
    void testGetAllTeachers() {
        teacherService.addTeacher(new Teacher("T001", "Alice", "alice@school.edu", "CS", 5));
        teacherService.addTeacher(new Teacher("T002", "Bob", "bob@school.edu", "Math", 3));
        teacherService.addTeacher(new Teacher("T003", "Charlie", "charlie@school.edu", "Physics", 9));

        List<Teacher> teachers = teacherService.getAllTeachers();

        assertEquals(3, teachers.size());
    }

    @Test
    @DisplayName("Should filter teachers by department case-insensitively")
    void testFindTeachersByDepartment() {
        teacherService.addTeacher(new Teacher("T001", "Alice", "alice@school.edu", "Computer Science", 5));
        teacherService.addTeacher(new Teacher("T002", "Bob", "bob@school.edu", "Mathematics", 7));
        teacherService.addTeacher(new Teacher("T003", "Charlie", "charlie@school.edu", "Computer Science", 2));

        List<Teacher> csTeachers = teacherService.findTeachersByDepartment("computer science");

        assertEquals(2, csTeachers.size());
        assertTrue(csTeachers.stream().allMatch(t -> t.getDepartment().equals("Computer Science")));
    }

    @Test
    @DisplayName("Should throw exception when filtering by blank department")
    void testFindTeachersByBlankDepartment() {
        assertThrows(IllegalArgumentException.class,
                () -> teacherService.findTeachersByDepartment("  "));
    }

    @Test
    @DisplayName("Should filter experienced teachers inclusively by threshold")
    void testGetExperiencedTeachers() {
        teacherService.addTeacher(new Teacher("T001", "Junior", "junior@school.edu", "CS", 2));
        teacherService.addTeacher(new Teacher("T002", "Boundary", "boundary@school.edu", "CS", 5));
        teacherService.addTeacher(new Teacher("T003", "Senior", "senior@school.edu", "Math", 10));

        List<Teacher> experienced = teacherService.getExperiencedTeachers(5);

        assertEquals(2, experienced.size());
        assertTrue(experienced.stream().allMatch(t -> t.getYearsOfExperience() >= 5));
    }

    @Test
    @DisplayName("Should throw exception when minimum years of experience is negative")
    void testGetExperiencedTeachersNegativeThreshold() {
        assertThrows(IllegalArgumentException.class,
                () -> teacherService.getExperiencedTeachers(-1));
    }

    @Test
    @DisplayName("Should remove existing teacher and return false for missing teacher")
    void testRemoveTeacher() {
        teacherService.addTeacher(new Teacher("T001", "Alice", "alice@school.edu", "CS", 4));
        assertEquals(1, teacherService.getTotalTeachers());

        assertTrue(teacherService.removeTeacher("T001"));
        assertFalse(teacherService.removeTeacher("T001"));
        assertEquals(0, teacherService.getTotalTeachers());
    }

    @Test
    @DisplayName("Should validate teacher entity constraints and return empty list when registry is empty")
    void testEdgeCases() {
        assertAll("Verify empty registry and model validation",
                () -> assertTrue(teacherService.getAllTeachers().isEmpty()),
                () -> assertEquals(0, teacherService.getTotalTeachers()),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Teacher("T010", "Bad Email", "invalid-email", "CS", 3)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Teacher("T011", "Negative Exp", "valid@school.edu", "CS", -2))
        );
    }
}