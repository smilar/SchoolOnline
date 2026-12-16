package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("StudentRegistry Advanced JUnit 5 Tests")
class StudentRegistryAdvancedTest {

    private StudentRegistry registry;
    private Student s1;
    private Student s2;
    private Student s3;

    @BeforeEach
    void setUp() {
        registry = new StudentRegistry();
        s1 = new Student("S1", "Alice", "alice@school.edu", 3.9, 20);
        s2 = new Student("S2", "Bob", "bob@school.edu", 3.2, 22);
        s3 = new Student("S3", "Charlie", "charlie@school.edu", 2.4, 19);

        registry.addStudent(s1);
        registry.addStudent(s2);
        registry.addStudent(s3);
    }


    @Nested
    @DisplayName("Search & Filter Tests")
    class SearchAndFilterTests {

        @Test
        @DisplayName("Should find student by email ignoring case")
        void shouldFindStudentByEmailCaseInsensitive() {
            Student found = registry.findStudentByEmail("ALICE@SCHOOL.EDU");
            assertNotNull(found);
            assertEquals("S1", found.getStudentId());
        }

        @Test
        @DisplayName("Should return null when searching non-existent or blank email")
        void shouldReturnNullForMissingOrBlankEmail() {
            assertNull(registry.findStudentByEmail("nobody@school.edu"));
            assertNull(registry.findStudentByEmail(""));
            assertNull(registry.findStudentByEmail(null));
        }

        @ParameterizedTest(name = "GPA range [{0}, {1}] -> expected count: {2}")
        @CsvSource({
                "3.0, 4.0, 2",
                "2.4, 3.9, 3",
                "3.95, 4.0, 0",
                "3.5, 4.0, 1"
        })
        @DisplayName("Should filter students by inclusive GPA range and handle invalid bounds")
        void shouldFilterByGpaRange(double min, double max, int expectedCount) {
            List<Student> result = registry.findStudentsByGpaRange(min, max);
            assertEquals(expectedCount, result.size());
        }

        @ParameterizedTest(name = "Email domain: {0}")
        @ValueSource(strings = {"@school.edu", "school.edu"})
        @DisplayName("Should find students matching email domain")
        void shouldFindStudentsByEmailDomain(String domain) {
            List<Student> matched = registry.findStudentsByEmailDomain(domain);
            assertFalse(matched.isEmpty());
        }

        @Test
        @DisplayName("Should return empty list for null domain")
        void shouldReturnEmptyForNullDomain() {
            assertTrue(registry.findStudentsByEmailDomain(null).isEmpty());
        }
    }

    @Nested
    @DisplayName("Sorting & Comparators Tests")
    class SortingTests {

        @Test
        @DisplayName("Should sort students by name case-insensitively")
        void shouldSortByName() {
            List<Student> sorted = registry.getAllStudentsSorted(
                    (a, b) -> a.getName().compareToIgnoreCase(b.getName())
            );
            assertEquals(List.of(s1, s2, s3), sorted);
        }

        @Test
        @DisplayName("Should sort students by GPA descending then name ascending")
        void shouldSortByGpaDescThenNameAsc() {
            Student s4 = new Student("S4", "Aaron", "aaron@school.edu", 3.9, 21);
            s4.setGpa(3.9);
            registry.addStudent(s4);

            List<Student> sorted = registry.getAllStudentsSorted((a, b) -> {
                int gpaCmp = Double.compare(b.getGpa(), a.getGpa());
                return gpaCmp != 0 ? gpaCmp : a.getName().compareToIgnoreCase(b.getName());
            });

            assertEquals(s4, sorted.get(0));
            assertEquals(s1, sorted.get(1));
        }

        @Test
        @DisplayName("Should handle empty registry when sorting")
        void shouldHandleEmptyRegistrySorting() {
            StudentRegistry empty = new StudentRegistry();
            assertTrue(empty.getAllStudentsSorted((a, b) -> a.getName().compareTo(b.getName())).isEmpty());
        }
    }

    @Nested
    @DisplayName("Statistics, Top-N & Percentiles Tests")
    class StatisticsTests {

        @Test
        @DisplayName("Should compute GPA distribution across grade buckets")
        void shouldComputeGpaDistribution() {
            Map<String, Integer> dist = registry.getGpaDistribution();
            assertNotNull(dist);
            assertEquals(1, dist.getOrDefault("A", 0));
            assertEquals(1, dist.getOrDefault("B", 0));
            assertEquals(1, dist.getOrDefault("C", 0));
        }

        @ParameterizedTest(name = "Top N = {0} -> expected size = {1}")
        @CsvSource({
                "0, 0",
                "2, 2",
                "10, 3"
        })
        @DisplayName("Should return top N students including edge cases")
        void shouldReturnTopNStudents(int n, int expectedSize) {
            List<Student> top = registry.getTopStudents(n);
            assertEquals(expectedSize, top.size());
            if (expectedSize > 0) {
                assertEquals(s1, top.get(0));
            }
        }

        @ParameterizedTest(name = "Percentile: {0}")
        @ValueSource(doubles = {0.0, 50.0, 100.0})
        @DisplayName("Should compute students by GPA percentile across boundaries")
        void shouldComputeByPercentile(double percentile) {
            assertDoesNotThrow(() -> registry.getStudentsByGpaPercentile(percentile));
        }

        @Test
        @DisplayName("Should handle empty registry in statistics methods")
        void shouldHandleEmptyRegistryStatistics() {
            StudentRegistry empty = new StudentRegistry();
            assertTrue(empty.getTopStudents(3).isEmpty());
            assertTrue(empty.getStudentsByGpaPercentile(50.0).isEmpty());
        }
    }

    @Nested
    @DisplayName("Repeated Stability Tests")
    class RepeatedRegistryTests {

        @RepeatedTest(value = 3, name = "Repeated lookup stability {currentRepetition}/{totalRepetitions}")
        @DisplayName("Should consistently return expected student across repeated lookups")
        void shouldConsistentlyFindStudent() {
            Student found = registry.findStudentByEmail("bob@school.edu");
            assertNotNull(found);
            assertEquals("S2", found.getStudentId());
        }
    }
}
