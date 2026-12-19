package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("StudentRegistry Parameterized & Performance Test Suite")
class StudentRegistryParameterizedTest {

    private StudentRegistry registry;

    @BeforeEach
    void setUp() {
        registry = new StudentRegistry();
    }

    /**
     * Provides 15 student records for bulk creation tests.
     *
     * @return stream of 15 student arguments (id, name, email, gpa)
     */
    static Stream<Arguments> bulkStudentProvider() {
        return Stream.of(
                Arguments.of("BULK001", "Alice Johnson", "alice.johnson@school.edu", 3.9),
                Arguments.of("BULK002", "Bob Smith", "bob.smith@school.edu", 3.5),
                Arguments.of("BULK003", "Charlie Brown", "charlie.brown@school.edu", 3.2),
                Arguments.of("BULK004", "Diana Prince", "diana.prince@school.edu", 4.0),
                Arguments.of("BULK005", "Ethan Hunt", "ethan.hunt@school.edu", 3.7),
                Arguments.of("BULK006", "Fatima Ali", "fatima.ali@school.edu", 3.85),
                Arguments.of("BULK007", "George Miller", "george.miller@school.edu", 2.9),
                Arguments.of("BULK008", "Hannah Abbott", "hannah.abbott@school.edu", 3.4),
                Arguments.of("BULK009", "Ibrahim Khalid", "ibrahim.khalid@school.edu", 3.6),
                Arguments.of("BULK010", "Julia Roberts", "julia.roberts@school.edu", 3.1),
                Arguments.of("BULK011", "Kevin Hart", "kevin.hart@school.edu", 2.5),
                Arguments.of("BULK012", "Lina Omar", "lina.omar@school.edu", 3.95),
                Arguments.of("BULK013", "Marcus Vance", "marcus.vance@school.edu", 2.8),
                Arguments.of("BULK014", "Nour Hassan", "nour.hassan@school.edu", 3.75),
                Arguments.of("BULK015", "Oscar Wilde", "oscar.wilde@school.edu", 3.3)
        );
    }

    @Nested
    @DisplayName("Email Validation Tests (@ValueSource)")
    class EmailValidationTests {

        @ParameterizedTest(name = "Valid email [{index}]: {0}")
        @ValueSource(strings = {
                "alice@school.edu",
                "bob.smith@university.edu",
                "charlie_brown@bootcamp.com",
                "diana123@online.org",
                "eva-marie@college.net",
                "frank.o.connor@edu.co.uk",
                "grace99@cs.mit.edu",
                "henry.lee@student.school.edu",
                "iris.chen@domain.io",
                "jack.wilson@academy.gov"
        })
        @DisplayName("Should accept 10 different valid email formats")
        void shouldAcceptValidEmails(String validEmail) {
            // Arrange
            Student student = new Student("STU_VALID", "Valid Student", validEmail);

            // Act & Assert
            assertDoesNotThrow(() -> registry.addStudent(student));
            assertEquals(1, registry.getStudentCount());
            assertEquals(validEmail, registry.findStudentById("STU_VALID").getEmail());
        }

        @ParameterizedTest(name = "Invalid email [{index}]: ''{0}''")
        @ValueSource(strings = {
                "",
                "   ",
                "plainaddress",
                "student.school.edu",
                "alice_smith",
                "123456",
                "user.name.com",
                "no-at-symbol.org",
                "missing_at.edu",
                "invalid.email.net"
        })
        @DisplayName("Should reject 10 different invalid email formats")
        void shouldRejectInvalidEmails(String invalidEmail) {
            // Arrange
            Student student = new Student("STU_INVALID", "Invalid Student", invalidEmail);

            // Act & Assert
            assertThrows(IllegalArgumentException.class, () -> registry.addStudent(student));
            assertEquals(0, registry.getStudentCount());
        }
    }

    @Nested
    @DisplayName("GPA Boundary Tests (@CsvSource)")
    class GpaBoundaryTests {

        @ParameterizedTest(name = "Student {0} ({1}) with GPA {3}")
        @CsvSource({
                "GPA001, Zero Student, zero@school.edu, 0.0",
                "GPA002, Low Student, low@school.edu, 1.5",
                "GPA003, Pass Student, pass@school.edu, 2.0",
                "GPA004, Mid Student, mid@school.edu, 2.5",
                "GPA005, Good Student, good@school.edu, 3.0",
                "GPA006, Honor Student, honor@school.edu, 3.5",
                "GPA007, Perfect Student, perfect@school.edu, 4.0"
        })
        @DisplayName("Should assign and retrieve boundary GPA values accurately")
        void shouldAssignAndRetrieveGpaValues(String id, String name, String email, double gpa) {
            // Arrange
            Student student = new Student(id, name, email);
            student.setGpa(gpa);

            // Act
            registry.addStudent(student);
            Student retrieved = registry.findStudentById(id);

            // Assert
            assertAll("Verify student data and GPA",
                    () -> assertNotNull(retrieved),
                    () -> assertEquals(id, retrieved.getStudentId()),
                    () -> assertEquals(name, retrieved.getName()),
                    () -> assertEquals(email, retrieved.getEmail()),
                    () -> assertEquals(gpa, retrieved.getGpa(), 0.001)
            );
        }
    }

    @Nested
    @DisplayName("Bulk Student Creation Tests (@MethodSource)")
    class BulkStudentCreationTests {

        @ParameterizedTest(name = "Record [{index}]: {0} - {1}")
        @MethodSource("com.bootcamp.onlineschool.StudentRegistryParameterizedTest#bulkStudentProvider")
        @DisplayName("Should add and retrieve each individual student from MethodSource")
        void shouldAddAndFindEachStudentFromMethodSource(String id, String name, String email, double gpa) {
            // Arrange
            Student student = new Student(id, name, email);
            student.setGpa(gpa);

            // Act
            registry.addStudent(student);
            Student found = registry.findStudentById(id);

            // Assert
            assertAll("Verify single record from bulk provider",
                    () -> assertEquals(1, registry.getStudentCount()),
                    () -> assertNotNull(found),
                    () -> assertEquals(name, found.getName()),
                    () -> assertEquals(gpa, found.getGpa(), 0.001)
            );
        }

        @Test
        @DisplayName("Should add all 15 students into registry and find every student by ID")
        void shouldAddAllFifteenStudentsAndVerifyRegistryState() {
            // Arrange
            List<Arguments> records = bulkStudentProvider().toList();

            // Act
            for (Arguments args : records) {
                Object[] values = args.get();
                Student student = new Student((String) values[0], (String) values[1], (String) values[2]);
                student.setGpa((Double) values[3]);
                registry.addStudent(student);
            }

            // Assert
            assertEquals(15, registry.getStudentCount());
            for (Arguments args : records) {
                Object[] values = args.get();
                String expectedId = (String) values[0];
                String expectedName = (String) values[1];
                double expectedGpa = (Double) values[3];

                Student found = registry.findStudentById(expectedId);
                assertAll("Verify bulk student " + expectedId,
                        () -> assertNotNull(found),
                        () -> assertEquals(expectedName, found.getName()),
                        () -> assertEquals(expectedGpa, found.getGpa(), 0.001)
                );
            }
        }
    }

    @Nested
    @DisplayName("Bonus Challenge 1: CSV File Source Tests")
    class CsvFileSourceTests {

        @ParameterizedTest(name = "CSV Record [{index}]: {0} - {1} (GPA {3})")
        @CsvFileSource(resources = "/test-students.csv", numLinesToSkip = 1)
        @DisplayName("Should load and validate all 20 student records from test-students.csv")
        void shouldProcessStudentRecordsFromCsvFile(String id, String name, String email, double gpa) {
            // Arrange
            Student student = new Student(id, name, email);
            student.setGpa(gpa);

            // Act
            registry.addStudent(student);
            Student found = registry.findStudentById(id);

            // Assert
            assertAll("Verify CSV record integrity",
                    () -> assertNotNull(found),
                    () -> assertEquals(id, found.getStudentId()),
                    () -> assertEquals(name, found.getName()),
                    () -> assertEquals(email, found.getEmail()),
                    () -> assertTrue(found.getGpa() >= 0.0 && found.getGpa() <= 4.0),
                    () -> assertEquals(gpa, found.getGpa(), 0.001)
            );
        }
    }

    @Nested
    @DisplayName("Bonus Challenge 2: Performance Tests")
    class PerformanceTests {

        private static final int LARGE_DATASET_SIZE = 1000;

        @Test
        @DisplayName("Should add 1000 students within performance time limit")
        void shouldAddThousandStudentsWithinTimeLimit() {
            assertTimeout(Duration.ofSeconds(2), () -> {
                for (int i = 1; i <= LARGE_DATASET_SIZE; i++) {
                    Student student = new Student(
                            String.format("PERF%04d", i),
                            "Student " + i,
                            "student" + i + "@school.edu"
                    );
                    student.setGpa(2.0 + (i % 21) * 0.1);
                    registry.addStudent(student);
                }
            });

            assertEquals(LARGE_DATASET_SIZE, registry.getStudentCount());
        }

        @RepeatedTest(value = 5, name = "Performance consistency run {currentRepetition}/{totalRepetitions}")
        @DisplayName("Should maintain consistent performance across 5 runs with 1000 students")
        void shouldMaintainConsistentBulkPerformance(RepetitionInfo info) {
            registry.clear();

            assertTimeout(Duration.ofSeconds(2), () -> {
                for (int i = 1; i <= LARGE_DATASET_SIZE; i++) {
                    Student student = new Student(
                            String.format("RUN%d_STU%04d", info.getCurrentRepetition(), i),
                            "Runner " + i,
                            "runner" + i + "@school.edu"
                    );
                    student.setGpa(3.5);
                    registry.addStudent(student);
                }
            });

            assertAll("Verify state after repeated bulk load",
                    () -> assertEquals(LARGE_DATASET_SIZE, registry.getStudentCount()),
                    () -> assertEquals(3.5, registry.getAverageGpa(), 0.001)
            );
        }

        @Test
        @DisplayName("Should search 1000-student registry quickly by ID and name")
        void shouldSearchLargeDatasetQuickly() {
            // Arrange
            for (int i = 1; i <= LARGE_DATASET_SIZE; i++) {
                Student student = new Student(
                        String.format("SRCH%04d", i),
                        "Learner " + i,
                        "learner" + i + "@school.edu"
                );
                student.setGpa(3.0);
                registry.addStudent(student);
            }

            // Act & Assert
            assertTimeout(Duration.ofMillis(500), () -> {
                for (int i = 1; i <= LARGE_DATASET_SIZE; i++) {
                    assertNotNull(registry.findStudentById(String.format("SRCH%04d", i)));
                }
                List<Student> matches = registry.findStudentsByName("Learner 500");
                assertEquals(1, matches.size());
                assertEquals("SRCH0500", matches.get(0).getStudentId());
            });
        }
    }
}