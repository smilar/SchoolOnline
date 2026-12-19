package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Teacher Domain Model Test Suite")
class TeacherTest {

    private Teacher teacher;
    private Course javaCourse;
    private Course dbCourse;

    @BeforeEach
    void setUp() {
        teacher = new Teacher("TCH001", "Dr. Sarah Ahmed", "sarah.ahmed@school.edu", "Computer Science", 6);
        javaCourse = new Course("CS101", "Introduction to Java", 3, "Dr. Sarah Ahmed", 30);
        dbCourse = new Course("CS202", "Database Systems", 4, "Dr. Sarah Ahmed", 30);
    }

    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        @DisplayName("Should create teacher with valid parameters")
        void shouldCreateTeacherWithValidParameters() {
            Teacher created = new Teacher("TCH010", "John Doe", "john@school.edu", "Mathematics", 4);

            assertAll("Verify all teacher fields",
                    () -> assertEquals("TCH010", created.getId()),
                    () -> assertEquals("John Doe", created.getName()),
                    () -> assertEquals("john@school.edu", created.getEmail()),
                    () -> assertEquals("Mathematics", created.getDepartment()),
                    () -> assertEquals(4, created.getYearsOfExperience()),
                    () -> assertEquals(0, created.getCourseCount())
            );
        }

        @Test
        @DisplayName("Should allow zero years of experience on creation")
        void shouldAllowZeroYearsOfExperience() {
            Teacher junior = new Teacher("TCH011", "Jane Smith", "jane@school.edu", "Physics", 0);

            assertEquals(0, junior.getYearsOfExperience());
            assertFalse(junior.isExperienced());
        }

        @Test
        @DisplayName("Should throw exception when email lacks '@' symbol")
        void shouldThrowExceptionWhenEmailInvalid() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Teacher("TCH012", "Invalid Email", "invalid.email.com", "CS", 3));
        }

        @Test
        @DisplayName("Should throw exception when years of experience is negative")
        void shouldThrowExceptionWhenExperienceIsNegative() {
            assertThrows(IllegalArgumentException.class,
                    () -> new Teacher("TCH013", "Negative Exp", "neg@school.edu", "CS", -1));
        }

        @Test
        @DisplayName("Should throw exception when id, name, or department is blank")
        void shouldThrowExceptionWhenRequiredStringsAreBlank() {
            assertAll("Verify null/blank string validation",
                    () -> assertThrows(IllegalArgumentException.class,
                            () -> new Teacher("", "Name", "a@school.edu", "CS", 2)),
                    () -> assertThrows(IllegalArgumentException.class,
                            () -> new Teacher("TCH014", "   ", "a@school.edu", "CS", 2)),
                    () -> assertThrows(IllegalArgumentException.class,
                            () -> new Teacher("TCH015", "Name", "a@school.edu", null, 2))
            );
        }
    }

    @Nested
    @DisplayName("Course Management Tests")
    class CourseManagementTests {

        @Test
        @DisplayName("Should add a valid course and increment course count")
        void shouldAddCourseAndIncrementCount() {
            boolean added = teacher.addCourse(javaCourse);

            assertTrue(added);
            assertEquals(1, teacher.getCourseCount());
            assertTrue(teacher.getCourses().contains(javaCourse));
        }

        @Test
        @DisplayName("Should add multiple distinct courses")
        void shouldAddMultipleDistinctCourses() {
            boolean addedFirst = teacher.addCourse(javaCourse);
            boolean addedSecond = teacher.addCourse(dbCourse);

            assertAll("Verify multiple courses added",
                    () -> assertTrue(addedFirst),
                    () -> assertTrue(addedSecond),
                    () -> assertEquals(2, teacher.getCourseCount())
            );
        }

        @Test
        @DisplayName("Should prevent adding duplicate course")
        void shouldNotAddDuplicateCourse() {
            teacher.addCourse(javaCourse);

            boolean addedAgain = teacher.addCourse(javaCourse);

            assertFalse(addedAgain);
            assertEquals(1, teacher.getCourseCount());
        }

        @Test
        @DisplayName("Should throw exception when adding null course")
        void shouldThrowExceptionWhenAddingNullCourse() {
            assertThrows(IllegalArgumentException.class, () -> teacher.addCourse(null));
        }

        @Test
        @DisplayName("Should remove an existing course and decrement count")
        void shouldRemoveExistingCourse() {
            teacher.addCourse(javaCourse);
            teacher.addCourse(dbCourse);

            boolean removed = teacher.removeCourse(javaCourse);

            assertTrue(removed);
            assertEquals(1, teacher.getCourseCount());
            assertFalse(teacher.getCourses().contains(javaCourse));
        }

        @Test
        @DisplayName("Should return false when removing non-assigned or null course")
        void shouldReturnFalseWhenRemovingNonAssignedCourse() {
            teacher.addCourse(javaCourse);

            assertAll("Verify non-existent and null removals",
                    () -> assertFalse(teacher.removeCourse(dbCourse)),
                    () -> assertFalse(teacher.removeCourse(null)),
                    () -> assertEquals(1, teacher.getCourseCount())
            );
        }
    }

    @Nested
    @DisplayName("Experience Tests")
    class ExperienceTests {

        @Test
        @DisplayName("Should return false when experience is less than 5 years")
        void shouldReturnFalseWhenExperienceBelowThreshold() {
            Teacher novice = new Teacher("TCH020", "Ali", "ali@school.edu", "CS", 4);

            assertFalse(novice.isExperienced());
        }

        @Test
        @DisplayName("Should return true when experience is exactly 5 years")
        void shouldReturnTrueAtExactThresholdOfFiveYears() {
            Teacher boundaryTeacher = new Teacher("TCH021", "Mona", "mona@school.edu", "CS", 5);

            assertTrue(boundaryTeacher.isExperienced());
        }

        @Test
        @DisplayName("Should return true when experience is greater than 5 years")
        void shouldReturnTrueWhenExperienceExceedsThreshold() {
            assertTrue(teacher.isExperienced());
        }

        @Test
        @DisplayName("Should reflect updated experience status after setter call")
        void shouldUpdateExperienceStatusWhenYearsChange() {
            Teacher growingTeacher = new Teacher("TCH022", "Omar", "omar@school.edu", "Math", 3);
            assertFalse(growingTeacher.isExperienced());

            growingTeacher.setYearsOfExperience(5);

            assertTrue(growingTeacher.isExperienced());
        }
    }

    @Nested
    @DisplayName("Validation Tests")
    class ValidationTests {

        @Test
        @DisplayName("Should accept valid email formats containing '@'")
        void shouldAcceptValidEmails() {
            teacher.setEmail("new.department.head@university.edu");

            assertEquals("new.department.head@university.edu", teacher.getEmail());
        }

        @Test
        @DisplayName("Should reject null or blank email on update")
        void shouldRejectNullOrBlankEmail() {
            assertAll("Verify null and blank email rejection",
                    () -> assertThrows(IllegalArgumentException.class, () -> teacher.setEmail(null)),
                    () -> assertThrows(IllegalArgumentException.class, () -> teacher.setEmail("   "))
            );
        }

        @Test
        @DisplayName("Should reject email without '@' symbol on update")
        void shouldRejectEmailWithoutAtSymbol() {
            assertThrows(IllegalArgumentException.class, () -> teacher.setEmail("teacher.school.edu"));
        }

        @Test
        @DisplayName("Should reject negative years of experience on update")
        void shouldRejectNegativeExperienceOnUpdate() {
            assertThrows(IllegalArgumentException.class, () -> teacher.setYearsOfExperience(-3));
        }

        @Test
        @DisplayName("Should reject null or blank department on update")
        void shouldRejectInvalidDepartmentOnUpdate() {
            assertAll("Verify department validation",
                    () -> assertThrows(IllegalArgumentException.class, () -> teacher.setDepartment(null)),
                    () -> assertThrows(IllegalArgumentException.class, () -> teacher.setDepartment(""))
            );
        }
    }
}
