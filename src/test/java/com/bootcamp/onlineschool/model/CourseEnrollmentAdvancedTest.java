package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Course Enrollment & Waitlist Advanced Test Suite")
class CourseEnrollmentAdvancedTest {

    private Course smallCourse;
    private Student student1;
    private Student student2;
    private Student student3;

    @BeforeEach
    void setUp() {
        smallCourse = new Course("CS301", "Data Structures", 4, "Dr. Alan", 3);
        student1 = new Student("STU001", "Alice", "alice@school.edu");
        student2 = new Student("STU002", "Bob", "bob@school.edu");
        student3 = new Student("STU003", "Charlie", "charlie@school.edu");
    }

    @Nested
    @DisplayName("Capacity Tests")
    class CapacityTests {

        @Test
        @DisplayName("Should default maxCapacity to 30 when not specified")
        void shouldDefaultMaxCapacityToThirty() {
            Course defaultCourse = new Course("CS100", "CS Fundamentals", 3, "Dr. Ada");

            assertAll("Verify default capacity state",
                    () -> assertEquals(30, defaultCourse.getMaxCapacity()),
                    () -> assertEquals(30, defaultCourse.getAvailableSeats()),
                    () -> assertFalse(defaultCourse.isFull())
            );
        }

        @Test
        @DisplayName("Should allow enrollment up to exact max capacity")
        void shouldAllowEnrollmentUpToCapacity() {
            assertTrue(smallCourse.enrollStudent());
            assertTrue(smallCourse.enrollStudent());
            assertTrue(smallCourse.enrollStudent());

            assertEquals(3, smallCourse.getEnrolledStudents());
            assertTrue(smallCourse.isFull());
        }

        @Test
        @DisplayName("Should reject enrollment beyond max capacity")
        void shouldRejectEnrollmentBeyondCapacity() {
            for (int i = 0; i < 3; i++) {
                smallCourse.enrollStudent();
            }

            boolean extraEnrolled = smallCourse.enrollStudent();

            assertAll("Verify capacity overflow rejected",
                    () -> assertFalse(extraEnrolled),
                    () -> assertEquals(3, smallCourse.getEnrolledStudents()),
                    () -> assertEquals(0, smallCourse.getAvailableSeats())
            );
        }

        @Test
        @DisplayName("Should accurately decrement available seats on each enrollment")
        void shouldDecrementAvailableSeatsOnEnrollment() {
            assertEquals(3, smallCourse.getAvailableSeats());

            smallCourse.enrollStudent();
            assertEquals(2, smallCourse.getAvailableSeats());

            smallCourse.enrollStudent();
            assertEquals(1, smallCourse.getAvailableSeats());

            smallCourse.enrollStudent();
            assertEquals(0, smallCourse.getAvailableSeats());
        }

        @Test
        @DisplayName("Should accurately increment available seats on unenrollment")
        void shouldIncrementAvailableSeatsOnUnenrollment() {
            smallCourse.enrollStudent();
            smallCourse.enrollStudent();
            assertEquals(1, smallCourse.getAvailableSeats());

            boolean unenrolled = smallCourse.unenrollStudent();

            assertTrue(unenrolled);
            assertEquals(2, smallCourse.getAvailableSeats());
        }

        @Test
        @DisplayName("Should report isFull as false initially and true at capacity")
        void shouldReportIsFullAccurately() {
            assertFalse(smallCourse.isFull());

            smallCourse.enrollStudent();
            smallCourse.enrollStudent();
            assertFalse(smallCourse.isFull());

            smallCourse.enrollStudent();
            assertTrue(smallCourse.isFull());
        }

        @Test
        @DisplayName("Should report isFull as false after dropping a student from full course")
        void shouldNotBeFullAfterDroppingStudent() {
            for (int i = 0; i < 3; i++) {
                smallCourse.enrollStudent();
            }
            assertTrue(smallCourse.isFull());

            smallCourse.unenrollStudent();

            assertFalse(smallCourse.isFull());
            assertEquals(1, smallCourse.getAvailableSeats());
        }

        @Test
        @DisplayName("Should handle single-seat course boundary correctly")
        void shouldHandleSingleSeatCourseEdgeCase() {
            Course singleSeat = new Course("CS999", "Honors Seminar", 1, "Dr. Grace", 1);

            assertAll("Verify single-seat boundary",
                    () -> assertEquals(1, singleSeat.getAvailableSeats()),
                    () -> assertTrue(singleSeat.enrollStudent()),
                    () -> assertTrue(singleSeat.isFull()),
                    () -> assertEquals(0, singleSeat.getAvailableSeats()),
                    () -> assertFalse(singleSeat.enrollStudent())
            );
        }
    }

    @Nested
    @DisplayName("Waitlist Tests")
    class WaitlistTests {

        private void fillCourse(Course course) {
            while (!course.isFull()) {
                course.enrollStudent();
            }
        }

        @Test
        @DisplayName("Should add student to waitlist when course is full")
        void shouldAddToWaitlistWhenCourseIsFull() {
            fillCourse(smallCourse);

            boolean added = smallCourse.addToWaitlist(student1);

            assertAll("Verify waitlisted student",
                    () -> assertTrue(added),
                    () -> assertEquals(1, smallCourse.getWaitlistSize()),
                    () -> assertTrue(smallCourse.getWaitlist().contains(student1))
            );
        }

        @Test
        @DisplayName("Should not add student to waitlist when seats are still available")
        void shouldNotAddToWaitlistWhenCourseNotFull() {
            boolean added = smallCourse.addToWaitlist(student1);

            assertFalse(added);
            assertEquals(0, smallCourse.getWaitlistSize());
        }

        @Test
        @DisplayName("Should maintain strict FIFO order on the waitlist")
        void shouldMaintainFifoWaitlistOrder() {
            fillCourse(smallCourse);

            smallCourse.addToWaitlist(student1);
            smallCourse.addToWaitlist(student2);
            smallCourse.addToWaitlist(student3);

            List<Student> waitlist = smallCourse.getWaitlist();
            assertAll("Verify FIFO order",
                    () -> assertEquals(3, waitlist.size()),
                    () -> assertEquals(student1, waitlist.get(0)),
                    () -> assertEquals(student2, waitlist.get(1)),
                    () -> assertEquals(student3, waitlist.get(2))
            );
        }

        @Test
        @DisplayName("Should promote first waitlisted student (FIFO) when a seat opens")
        void shouldMoveFromWaitlistToEnrolledInFifoOrder() {
            fillCourse(smallCourse);
            smallCourse.addToWaitlist(student1);
            smallCourse.addToWaitlist(student2);

            smallCourse.unenrollStudent();
            Student promoted = smallCourse.promoteFromWaitlist();

            assertAll("Verify FIFO promotion to enrolled",
                    () -> assertEquals(student1, promoted),
                    () -> assertTrue(smallCourse.isFull()),
                    () -> assertEquals(1, smallCourse.getWaitlistSize()),
                    () -> assertEquals(student2, smallCourse.getWaitlist().get(0))
            );
        }

        @Test
        @DisplayName("Should return null when promoting while course is full or waitlist is empty")
        void shouldReturnNullWhenPromotionNotPossible() {
            assertNull(smallCourse.promoteFromWaitlist());

            fillCourse(smallCourse);
            smallCourse.addToWaitlist(student1);

            assertNull(smallCourse.promoteFromWaitlist());
            assertEquals(1, smallCourse.getWaitlistSize());
        }

        @Test
        @DisplayName("Should enforce waitlist capacity limits")
        void shouldEnforceWaitlistCapacityLimits() {
            fillCourse(smallCourse);
            smallCourse.setMaxWaitlistCapacity(2);

            assertTrue(smallCourse.addToWaitlist(student1));
            assertTrue(smallCourse.addToWaitlist(student2));
            assertTrue(smallCourse.isWaitlistFull());

            boolean thirdAdded = smallCourse.addToWaitlist(student3);

            assertFalse(thirdAdded);
            assertEquals(2, smallCourse.getWaitlistSize());
        }

        @Test
        @DisplayName("Should prevent duplicate waitlist entries and reject null students")
        void shouldPreventDuplicateAndNullWaitlistEntries() {
            fillCourse(smallCourse);
            smallCourse.addToWaitlist(student1);

            assertAll("Verify duplicate and null protection",
                    () -> assertFalse(smallCourse.addToWaitlist(student1)),
                    () -> assertThrows(IllegalArgumentException.class, () -> smallCourse.addToWaitlist(null)),
                    () -> assertEquals(1, smallCourse.getWaitlistSize())
            );
        }
    }

    @Nested
    @DisplayName("Repeated Enrollment Tests (@RepeatedTest(10))")
    class RepeatedEnrollmentTests {

        @RepeatedTest(value = 10, name = "Concurrent enrollment run {currentRepetition}/{totalRepetitions}")
        @DisplayName("Should handle concurrent enrollments without exceeding max capacity")
        void shouldHandleConcurrentEnrollmentSafely(RepetitionInfo info) throws InterruptedException {
            int capacity = 10;
            int totalAttempts = 25;
            Course concurrentCourse = new Course("CS_CONC_" + info.getCurrentRepetition(), "Concurrency", 3, "Dr. Doug", capacity);

            ExecutorService executor = Executors.newFixedThreadPool(5);
            CountDownLatch startGate = new CountDownLatch(1);
            CountDownLatch doneGate = new CountDownLatch(totalAttempts);
            AtomicInteger successfulEnrollments = new AtomicInteger(0);

            try {
                for (int i = 0; i < totalAttempts; i++) {
                    executor.submit(() -> {
                        try {
                            startGate.await();
                            if (concurrentCourse.enrollStudent()) {
                                successfulEnrollments.incrementAndGet();
                            }
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        } finally {
                            doneGate.countDown();
                        }
                    });
                }
                startGate.countDown();
                assertTrue(doneGate.await(5, TimeUnit.SECONDS));
            } finally {
                executor.shutdownNow();
            }

            assertAll("Verify thread-safe capacity enforcement",
                    () -> assertEquals(capacity, successfulEnrollments.get()),
                    () -> assertEquals(capacity, concurrentCourse.getEnrolledStudents()),
                    () -> assertEquals(0, concurrentCourse.getAvailableSeats()),
                    () -> assertTrue(concurrentCourse.isFull())
            );
        }

        @RepeatedTest(value = 10, name = "Enroll/drop cycle {currentRepetition}/{totalRepetitions}")
        @DisplayName("Should preserve consistent state across repeated enrollment and drop cycles")
        void shouldPreserveStateAcrossEnrollDropCycles(RepetitionInfo info) {
            Course cycleCourse = new Course("CS_CYC", "Algorithms", 3, "Dr. Knuth", 5);
            int cycles = info.getCurrentRepetition();

            for (int c = 0; c < cycles; c++) {
                for (int i = 0; i < 5; i++) {
                    assertTrue(cycleCourse.enrollStudent());
                }
                assertTrue(cycleCourse.isFull());

                for (int i = 0; i < 5; i++) {
                    assertTrue(cycleCourse.unenrollStudent());
                }
                assertEquals(0, cycleCourse.getEnrolledStudents());
                assertEquals(5, cycleCourse.getAvailableSeats());
            }
        }

        @RepeatedTest(value = 10, name = "Waitlist promotion consistency {currentRepetition}/{totalRepetitions}")
        @DisplayName("Should consistently promote waitlisted students in FIFO order")
        void shouldConsistentlyPromoteFromWaitlist(RepetitionInfo info) {
            Course wlCourse = new Course("CS_WL", "Systems", 3, "Dr. Tanenbaum", 2);
            wlCourse.enrollStudent();
            wlCourse.enrollStudent();

            List<Student> queued = new ArrayList<>();
            for (int i = 1; i <= 4; i++) {
                Student s = new Student("WL_" + info.getCurrentRepetition() + "_" + i, "Student " + i, "s" + i + "@school.edu");
                queued.add(s);
                assertTrue(wlCourse.addToWaitlist(s));
            }

            for (Student expected : queued) {
                assertTrue(wlCourse.unenrollStudent());
                assertEquals(expected, wlCourse.promoteFromWaitlist());
            }

            assertAll("Verify post-promotion state",
                    () -> assertEquals(0, wlCourse.getWaitlistSize()),
                    () -> assertTrue(wlCourse.isFull())
            );
        }

        @RepeatedTest(value = 10, name = "Seat invariant check {currentRepetition}/{totalRepetitions}")
        @DisplayName("Should always preserve enrolled + available == maxCapacity invariant")
        void shouldPreserveSeatCountInvariant(RepetitionInfo info) {
            int maxCap = info.getCurrentRepetition() + 2;
            Course invCourse = new Course("CS_INV", "Discrete Math", 3, "Dr. Euler", maxCap);

            for (int i = 0; i < maxCap + 3; i++) {
                invCourse.enrollStudent();
                assertEquals(maxCap, invCourse.getEnrolledStudents() + invCourse.getAvailableSeats());
            }

            for (int i = 0; i < maxCap + 3; i++) {
                invCourse.unenrollStudent();
                assertEquals(maxCap, invCourse.getEnrolledStudents() + invCourse.getAvailableSeats());
            }
        }

        @RepeatedTest(value = 10, name = "Underflow protection run {currentRepetition}/{totalRepetitions}")
        @DisplayName("Should never allow negative enrolled count on repeated unenroll attempts")
        void shouldPreventNegativeEnrolledCount(RepetitionInfo info) {
            Course emptyCourse = new Course("CS_EMP", "Compilers", 4, "Dr. Aho", 5);
            int enrolls = info.getCurrentRepetition() % 4;

            for (int i = 0; i < enrolls; i++) {
                emptyCourse.enrollStudent();
            }
            for (int i = 0; i < enrolls + 5; i++) {
                emptyCourse.unenrollStudent();
            }

            assertAll("Verify zero floor invariant",
                    () -> assertEquals(0, emptyCourse.getEnrolledStudents()),
                    () -> assertEquals(5, emptyCourse.getAvailableSeats()),
                    () -> assertFalse(emptyCourse.isFull())
            );
        }
    }
}