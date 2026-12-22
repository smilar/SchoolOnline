package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for Student class
 * Demonstrates:
 * - Test setup with @BeforeEach
 * - Assertions (assertEquals, assertTrue, assertThrows, etc.)
 * - Test naming conventions
 * - Test organization
 */
@DisplayName("Student Class Tests")
public class StudentTest {

    private Student student;

    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "John Doe", "john@school.edu",20);
    }

    @Test
    @DisplayName("Should create student with valid data")
    public void testStudentCreation() {
        assertNotNull(student);
        assertEquals("STU001", student.getStudentId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@school.edu", student.getEmail());
        assertEquals(0.0, student.getGpa());
    }

    @Test
    @DisplayName("Should validate email format")
    public void testEmailValidation() {
        assertTrue(student.isValidEmail());

        Student invalidStudent = new Student("STU002", "Jane Doe", "invalid-email", 23 ,3.0);
        assertFalse(invalidStudent.isValidEmail());
        Student std1= new Student("STU003", "Alice", "alice@school.edu", 21, 3.5);
        assertTrue(std1.isValidEmail());
        Student std2= new Student("STU004", "Bob", "bob.se@school.edu", 22, 3.8);
        assertTrue(std2.isValidEmail());
        Student std3= new Student("STU005", "Charlie", "charlie@gmail.com", 23, 3.2);
        assertFalse(std3.isValidEmail());
        Student std4= new Student("STU006", "David", "david@school.com", 24, 3.9);
        assertFalse(std4.isValidEmail());
        Student std5= new Student("STU007", "Eve","Invalid", 25, 3.1);
        assertFalse(std5.isValidEmail());
    }

    @Test
    @DisplayName("Should set and get age correctly")
    public void testAgeSetterGetter() {
      student.setAge(16);
      assertEquals(16, student.getAge());
      student.setAge(50);
      assertEquals(50, student.getAge());
      student.setAge(100);
      assertEquals(100, student.getAge());
    }

    @Test
    @DisplayName("Should throw exception for invalid age")
    public void testInvalidAge(){
        assertThrows(IllegalArgumentException.class,()-> student.setAge(15));
        assertThrows(IllegalArgumentException.class,()-> student.setAge(101));
        assertThrows(IllegalArgumentException.class,()-> student.setAge(-5));
    }
    @Test
    @DisplayName("Should throw exception for invalid age in constructor")
    public void testInvalidAgeInConstructor(){
      assertThrows( IllegalArgumentException.class,
         () -> new Student("STU003", "Invalid Age", "invalid@school.edu", 15)
        );
    }

    @Test
    @DisplayName("Should set and get GPA correctly")
    public void testGpaSetterGetter() {
        student.setGpa(3.5);
        assertEquals(3.5, student.getGpa());

        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());

        student.setGpa(0.0);
        assertEquals(0.0, student.getGpa());
    }

    @Test
    @DisplayName("Should throw exception for invalid GPA")
    public void testInvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(4.5));
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(-1.0));
    }

    @Test
    @DisplayName("Should update student information")
    public void testUpdateStudentInfo() {
        student.setName("Jane Doe");
        student.setEmail("jane@school.edu");

        assertEquals("Jane Doe", student.getName());
        assertEquals("jane@school.edu", student.getEmail());
    }

    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        student.setGpa(3.8);
        String result = student.toString();

        assertTrue(result.contains("STU001"));
        assertTrue(result.contains("John Doe"));
        assertTrue(result.contains("john@school.edu"));
        assertTrue(result.contains("age=20"));
        assertTrue(result.contains("3.80"));
    }

    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", "different@school.edu",22);
        Student student3 = new Student("STU002", "John Doe", "john@school.edu",23);

        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());
    }
}
