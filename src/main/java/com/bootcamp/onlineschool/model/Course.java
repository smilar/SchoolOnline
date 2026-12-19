package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Course class supporting enrollment, capacity management, and FIFO waitlist handling.
 */
public class Course {
    public static final int DEFAULT_MAX_CAPACITY = 30;
    public static final int DEFAULT_MAX_WAITLIST_CAPACITY = 10;

    private String courseId;
    private String courseName;
    private int credits;
    private String instructor;
    private int maxCapacity;
    private int enrolledStudents;
    private final List<Student> waitlist;
    private int maxWaitlistCapacity;

    /**
     * Constructs a Course with the default maximum capacity (30).
     *
     * @param courseId   unique course identifier
     * @param courseName course title
     * @param credits    credit hours
     * @param instructor assigned instructor name
     */
    public Course(String courseId, String courseName, int credits, String instructor) {
        this(courseId, courseName, credits, instructor, DEFAULT_MAX_CAPACITY);
    }

    /**
     * Constructs a Course with an explicit maximum student capacity.
     *
     * @param courseId    unique course identifier
     * @param courseName  course title
     * @param credits     credit hours
     * @param instructor  assigned instructor name
     * @param maxStudents maximum student capacity
     */
    public Course(String courseId, String courseName, int credits, String instructor, int maxStudents) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
        this.instructor = instructor;
        this.maxCapacity = maxStudents;
        this.enrolledStudents = 0;
        this.waitlist = new ArrayList<>();
        this.maxWaitlistCapacity = DEFAULT_MAX_WAITLIST_CAPACITY;
    }

    /**
     * Returns the course ID.
     *
     * @return course ID
     */
    public String getCourseId() {
        return courseId;
    }

    /**
     * Returns the course name.
     *
     * @return course name
     */
    public String getCourseName() {
        return courseName;
    }

    /**
     * Returns the number of credits.
     *
     * @return credit count
     */
    public int getCredits() {
        return credits;
    }

    /**
     * Returns the instructor's name.
     *
     * @return instructor name
     */
    public String getInstructor() {
        return instructor;
    }

    /**
     * Returns the maximum number of students allowed in the course.
     *
     * @return maximum capacity
     */
    public int getMaxStudents() {
        return maxCapacity;
    }

    /**
     * Returns the maximum capacity of the course.
     *
     * @return maximum capacity
     */
    public int getMaxCapacity() {
        return maxCapacity;
    }

    /**
     * Returns the current number of enrolled students.
     *
     * @return enrolled student count
     */
    public int getEnrolledStudents() {
        return enrolledStudents;
    }

    /**
     * Returns the number of remaining seats available for enrollment.
     *
     * @return available seat count
     */
    public int getAvailableSeats() {
        return maxCapacity - enrolledStudents;
    }

    /**
     * Checks whether the course has reached maximum capacity.
     *
     * @return true if enrolledStudents >= maxCapacity, false otherwise
     */
    public boolean isFull() {
        return enrolledStudents >= maxCapacity;
    }

    /**
     * Enrolls one student if seats are available.
     *
     * @return true if enrollment succeeded, false if the course is full
     */
    public synchronized boolean enrollStudent() {
        if (isFull()) {
            return false;
        }
        enrolledStudents++;
        return true;
    }

    /**
     * Unenrolls one student if at least one student is enrolled.
     *
     * @return true if unenrollment succeeded, false if no students are enrolled
     */
    public synchronized boolean unenrollStudent() {
        if (enrolledStudents <= 0) {
            return false;
        }
        enrolledStudents--;
        return true;
    }

    /**
     * Adds a student to the waitlist when the course is full.
     *
     * @param student the student to add to the waitlist
     * @return true if added, false if course is not full, student is already waitlisted, or waitlist is full
     * @throws IllegalArgumentException if student is null
     */
    public synchronized boolean addToWaitlist(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (!isFull() || waitlist.contains(student) || waitlist.size() >= maxWaitlistCapacity) {
            return false;
        }
        return waitlist.add(student);
    }

    /**
     * Moves the next student (FIFO) from the waitlist into enrolled status if a seat is available.
     *
     * @return the promoted Student, or null if the course is full or waitlist is empty
     */
    public synchronized Student promoteFromWaitlist() {
        if (isFull() || waitlist.isEmpty()) {
            return null;
        }
        Student nextStudent = waitlist.remove(0);
        enrolledStudents++;
        return nextStudent;
    }

    /**
     * Removes a specific student from the waitlist.
     *
     * @param student student to remove
     * @return true if removed, false otherwise
     */
    public synchronized boolean removeFromWaitlist(Student student) {
        if (student == null) {
            return false;
        }
        return waitlist.remove(student);
    }

    /**
     * Returns an unmodifiable snapshot of the current waitlist in FIFO order.
     *
     * @return list of waitlisted students
     */
    public synchronized List<Student> getWaitlist() {
        return Collections.unmodifiableList(new ArrayList<>(waitlist));
    }

    /**
     * Returns the current number of students on the waitlist.
     *
     * @return waitlist size
     */
    public synchronized int getWaitlistSize() {
        return waitlist.size();
    }

    /**
     * Returns the maximum waitlist capacity.
     *
     * @return max waitlist capacity
     */
    public int getMaxWaitlistCapacity() {
        return maxWaitlistCapacity;
    }

    /**
     * Updates the maximum waitlist capacity.
     *
     * @param maxWaitlistCapacity non-negative waitlist limit
     */
    public void setMaxWaitlistCapacity(int maxWaitlistCapacity) {
        if (maxWaitlistCapacity < 0) {
            throw new IllegalArgumentException("Max waitlist capacity cannot be negative");
        }
        this.maxWaitlistCapacity = maxWaitlistCapacity;
    }

    /**
     * Checks whether the waitlist has reached its capacity limit.
     *
     * @return true if waitlist is full, false otherwise
     */
    public synchronized boolean isWaitlistFull() {
        return waitlist.size() >= maxWaitlistCapacity;
    }

    /**
     * Updates the course instructor.
     *
     * @param instructor new instructor name
     */
    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    @Override
    public String toString() {
        return String.format("Course{id='%s', name='%s', credits=%d, instructor='%s', enrolled=%d/%d}",
                courseId, courseName, credits, instructor, enrolledStudents, maxCapacity);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(courseId, course.courseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }
}