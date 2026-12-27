package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.util.HashMap;
import java.util.Collections;
import java.util.Map;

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
        student = new Student("STU001", "John Doe", "john@school.edu");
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
        
        Student invalidStudent = new Student("STU002", "Jane Doe", "invalid-email");
        assertFalse(invalidStudent.isValidEmail());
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
        assertTrue(result.contains("3.80"));
          
      
    }
    
    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", "different@school.edu");
        Student student3 = new Student("STU002", "John Doe", "john@school.edu");
        
        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());
    }


    @Test
    @DisplayName("Should get and set valid age values (16, 50, 100)")
    public void testValidAgeValues() {
        Student student16 = new Student("STU010", "Yara", "yara@school.edu", 3.9, 16);
        Student student50 = new Student("STU011", "sara", "sara@school.edu", 3.0, 50);
        Student student100 = new Student("STU012", "lara", "lara@school.edu", 2.5, 100);

        assertEquals(16, student16.getAge());
        assertEquals(50, student50.getAge());
        assertEquals(100, student100.getAge());
    }

   @Test
   @DisplayName("should throw exception for invalid age values (15, 101, -5)")
   public void testInvalidAgeValues() {
    assertThrows(IllegalArgumentException.class, () -> student.setAge(15));
    assertThrows(IllegalArgumentException.class, () -> student.setAge(101));
    assertThrows(IllegalArgumentException.class, () -> student.setAge(-5));
   }

   @Test
   @DisplayName("Should update age through setter")
   public void testUpdateAgeThroughSetter() {
    student.setAge(22);
    assertEquals(22, student.getAge());
   }
 
   @Test
   @DisplayName("Should validate email domain @school.edu")
   public void testValidEmail() {
    Student s1 = new Student("STU001", "Student1", "student@school.edu");
    Student s2 = new Student("STU002", "John", "john.doe@school.edu");

    assertTrue(s1.isValidEmail());
    assertTrue(s2.isValidEmail());
   }
   
   @Test
   @DisplayName("Should reject emails not ending with @school.edu or invalid format")
   public void testInvalidEmails() {
    Student s3 = new Student("STU003", "Student3", "student@gmail.com");
    Student s4 = new Student("STU004", "student4", "student@school.com");
    Student s5 = new Student("STU005", "Invalid User", "invalid");

    assertFalse(s3.isValidEmail());
    assertFalse(s4.isValidEmail());
    assertFalse(s5.isValidEmail());
   
   }

@Test
@DisplayName("Should enroll in courses and calculate total credits")
public void testEnrollInCoursesAndTotalCredits(){
    Course javaCourse = new Course("cs101", "java", 3);
    Course dbCourse = new Course("CS102", "Databases", 4);
student.enrollInCourse(javaCourse);
student.enrollInCourse(dbCourse);

assertEquals(2, student.getEnrolledCourses().size());
assertEquals(7, student.getTotalCredits());
} 

@Test
@DisplayName("Should prevent duplicate course enrollment")
public void testDuplicateEnrollmentPrevention(){
    Course javaCourse = new Course("cs101", "java", 3);
    Course sameIdCourse = new Course("cs101", "java copy", 3);
student.enrollInCourse(javaCourse);
student.enrollInCourse(sameIdCourse);

assertEquals(1, student.getEnrolledCourses().size());
assertEquals(3, student.getTotalCredits());
} 

@Test
@DisplayName("Should drop enrolled course and update credits")
public void testDropCourse(){
    Course javaCourse = new Course("cs101", "java", 3);
    Course dbCourse = new Course("CS102", "Databases", 4);
student.enrollInCourse(javaCourse);
student.enrollInCourse(dbCourse);

assertTrue(student.dropCourse("cs101"));
assertEquals(1, student.getEnrolledCourses().size());
assertEquals(4, student.getTotalCredits());
} 

/*@Test
@DisplayName("Should return false when non-existent course")
public void testEnrollInCoursesAndTotalCredits(){
    Course javaCourse = new Course("cs101", "java", 3);   
student.enrollInCourse(javaCourse);


assertFalse(student.dropCourse("cs102"));
assertEquals(1, student.getEnrolledCourses().size());
assertEquals(3, student.getTotalCredits());
} 
*/
   
   
 @Test 
 @DisplayName("Should calculate perfect GPA for all A grades") 
 public void testCalculateGpaPerfectAllA(){
    Course cs101 = new Course("CS101","Java", 3);
    Course cs102 = new Course("CS102", "Algorithms", 4);

    Map<Course, String> grades = new HashMap<>();
    grades.put(cs101, "A");
    grades.put(cs102, "A");

    double gpa = student.calculateGpa(grades);

    assertEquals(4.0, gpa, 0.0001);
    assertEquals(4.0, student.getGpa(), 0.0001);

 } 
@Test 
 @DisplayName("Should calculate mixed grades") 
 public void testCalculateMixedGradesGpa(){
    Course cs101 = new Course("CS101","Java", 3);
    Course cs102 = new Course("CS102", "Algorithms", 3);
    Course cs103 = new Course("CS103", "LM", 3);

    Map<Course, String> grades = new HashMap<>();
    grades.put(cs101, "A");
    grades.put(cs102, "B");
    grades.put(cs103, "C");

    double gpa = student.calculateGpa(grades);

    assertEquals(3.0, gpa, 0.0001);
    assertEquals(3.0, student.getGpa(), 0.0001);

 } 

 @Test 
 @DisplayName("Should handle invalid grade") 
 public void testCalculateGpaInvalidGrades(){
    Course cs101 = new Course("CS101", "Java", 3);
    Course cs102 = new Course("CS102", "Math", 3);
    Course cs103 = new Course("CS103", "Physics", 2);

    Map<Course, String> grades = new HashMap<>();
    grades.put(cs101, "B");
    grades.put(cs102, "Invalid");
    grades.put(cs103, "null");
    
    double gpa = student.calculateGpa(grades);

    assertEquals(3.0, gpa, 0.0001);
    assertEquals(3.0, student.getGpa(), 0.0001);

 } 

@Test
@DisplayName("Should return 0.0 GPA for empty grade map")
public void testCalculateGpaEmptyMap() {
    double gpa = student.calculateGpa(Collections.emptyMap());

    assertEquals(0.0, gpa, 0.0001);
    assertEquals(0.0, student.getGpa(), 0.0001);
    }

@Test
@DisplayName("Should weight GPA by different course credits")
    public void testCalculateGpaDifferentCredits() {
        Course lab = new Course("CS100", "Lab", 1);          // A = 4.0 -> 4.0
        Course seminar = new Course("CS200", "Seminar", 2);  // C = 2.0 -> 4.0
        Course capstone = new Course("CS400", "Capstone", 6);// B = 3.0 -> 18.0
        // المجموع = 26.0 / 9 = 2.8888...

        Map<Course, String> grades = new HashMap<>();
        grades.put(lab, "A");
        grades.put(seminar, "C");
        grades.put(capstone, "B");

        double gpa = student.calculateGpa(grades);

        assertEquals(26.0 / 9.0, gpa, 0.0001);
        assertEquals(26.0 / 9.0, student.getGpa(), 0.0001);
    }





}
