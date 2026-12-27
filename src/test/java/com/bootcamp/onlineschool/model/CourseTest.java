package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;


@DisplayName("Course class test")
public class CourseTest {
    private Course course;

@BeforeEach
public void setUp() {
    course = new Course("cs101", "java", 3);
}

@Test 
@DisplayName("Should create course with valid fields")
public void testCourseCreation(){
    assertEquals("cs101", course.getCourseId());
    assertEquals("java", course.getName());
    assertEquals(3, course.getCredits());
}

@Test 
@DisplayName("Should update course fields with setters")
public void testCourseSetters(){
    course.setName("Intro to Java");
    course.setCredits(4);
    
    assertEquals("Intro to Java", course.getName());
    assertEquals(4, course.getCredits());
}

@Test 
@DisplayName("Should reject 0 or negative credits")
public void testRejectCourseWithZeroOrNegativeCredits(){

  assertThrows(IllegalArgumentException.class ,() -> new Course("CS101", "Java", 0));
  assertThrows(IllegalArgumentException.class ,() -> new Course("CS101", "Java", -2));
}

    @Test
    @DisplayName("Should compare courses by courseId")
    public void testEqualsAndHashCode() {
        Course c1 = new Course("CS101", "Java", 3);
        Course c2 = new Course("CS101", "Different Name", 4);
        Course c3 = new Course("CS102", "Databases", 3);

        assertEquals(c1, c2);
        assertNotEquals(c1, c3);
        assertEquals(c1.hashCode(), c2.hashCode());
    }

    @Test
    @DisplayName("Should include course info in toString")
    public void testToString() {
        Course course = new Course("CS101", "Java", 3);
        String result = course.toString();

        assertTrue(result.contains("CS101"));
        assertTrue(result.contains("Java"));
        assertTrue(result.contains("3"));
    }

}