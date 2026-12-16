package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Course Model Unit Tests")
class CourseTest {

    private Course course;

    @BeforeEach
    void setUp() {
        course = new Course("CS101", "Intro to Java", 3);
    }

    @Nested
    @DisplayName("Constructor & Validation Tests")
    class ConstructorTests {

        @Test
        @DisplayName("Should create course with valid fields")
        void shouldCreateCourseWithValidFields() {
            assertAll("Course fields",
                    () -> assertEquals("CS101", course.getCourseId()),
                    () -> assertEquals("Intro to Java", course.getName()),
                    () -> assertEquals(3, course.getCredits())
            );
        }

        @ParameterizedTest(name = "Valid credits value: {0}")
        @ValueSource(ints = {1, 2, 3, 4, 6, 10})
        @DisplayName("Should accept positive credit values")
        void shouldAcceptPositiveCredits(int credits) {
            Course c = new Course("MATH201", "Calculus", credits);
            assertEquals(credits, c.getCredits());
        }

        @ParameterizedTest(name = "Invalid credits value: {0}")
        @ValueSource(ints = {0, -1, -3, -100})
        @DisplayName("Should throw IllegalArgumentException for zero or negative credits in constructor")
        void shouldThrowExceptionForInvalidCreditsInConstructor(int invalidCredits) {
            IllegalArgumentException ex = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Course("CS102", "Data Structures", invalidCredits)
            );
            assertEquals("Credits must be positive", ex.getMessage());
        }

        @ParameterizedTest(name = "Course ID: {0}, Name: {1}, Credits: {2}")
        @CsvSource({
                "CS201, Algorithms, 4",
                "ENG101, English Composition, 2",
                "PHY101, Physics I, 5"
        })
        @DisplayName("Should construct multiple courses from CSV data")
        void shouldConstructFromCsv(String id, String name, int credits) {
            Course c = new Course(id, name, credits);
            assertAll(
                    () -> assertEquals(id, c.getCourseId()),
                    () -> assertEquals(name, c.getName()),
                    () -> assertEquals(credits, c.getCredits())
            );
        }
    }

    @Nested
    @DisplayName("Getters and Setters Tests")
    class GetterSetterTests {

        @Test
        @DisplayName("Should update courseId using setter")
        void shouldUpdateCourseId() {
            course.setCourseId("CS105");
            assertEquals("CS105", course.getCourseId());
        }

        @Test
        @DisplayName("Should update name using setter")
        void shouldUpdateName() {
            course.setName("Advanced Java");
            assertEquals("Advanced Java", course.getName());
        }

        @ParameterizedTest(name = "Update credits to valid value: {0}")
        @ValueSource(ints = {1, 2, 5, 8})
        @DisplayName("Should update credits when value is positive")
        void shouldUpdateCreditsWhenPositive(int newCredits) {
            course.setCredits(newCredits);
            assertEquals(newCredits, course.getCredits());
        }

        @ParameterizedTest(name = "Reject invalid credits update: {0}")
        @ValueSource(ints = {0, -1, -20})
        @DisplayName("Should throw IllegalArgumentException when setting non-positive credits")
        void shouldThrowWhenSettingNonPositiveCredits(int invalidCredits) {
            assertThrows(IllegalArgumentException.class, () -> course.setCredits(invalidCredits));
            assertEquals(3, course.getCredits());
        }
    }

    @Nested
    @DisplayName("Equals, HashCode, and ToString Tests")
    class ObjectMethodsTests {

        @Test
        @DisplayName("Should be equal to itself")
        void shouldBeEqualToItself() {
            assertEquals(course, course);
        }

        @Test
        @DisplayName("Should be equal to another course with same courseId")
        void shouldBeEqualWhenSameCourseId() {
            Course sameIdCourse = new Course("CS101", "Different Name", 5);
            assertEquals(course, sameIdCourse);
            assertEquals(course.hashCode(), sameIdCourse.hashCode());
        }

        @Test
        @DisplayName("Should not be equal to course with different courseId")
        void shouldNotBeEqualWhenDifferentCourseId() {
            Course differentIdCourse = new Course("CS102", "Intro to Java", 3);
            assertNotEquals(course, differentIdCourse);
        }

        @Test
        @DisplayName("Should not be equal to null or different type")
        void shouldNotBeEqualToNullOrDifferentType() {
            assertNotEquals(null, course);
            assertNotEquals("CS101", course);
        }

        @Test
        @DisplayName("Should format toString with courseId, name, and credits")
        void shouldFormatToStringProperly() {
            String str = course.toString();
            assertAll(
                    () -> assertTrue(str.contains("CS101")),
                    () -> assertTrue(str.contains("Intro to Java")),
                    () -> assertTrue(str.contains("3"))
            );
        }
    }

    @Nested
    @DisplayName("Repeated Stability Tests")
    class RepeatedTests {

        @RepeatedTest(value = 3, name = "Repeated state check {currentRepetition} of {totalRepetitions}")
        @DisplayName("Should consistently maintain course state across repetitions")
        void shouldMaintainStateAcrossRepetitions(RepetitionInfo info) {
            course.setCredits(info.getCurrentRepetition() + 1);
            assertEquals(info.getCurrentRepetition() + 1, course.getCredits());
            assertEquals("CS101", course.getCourseId());
        }
    }
}
