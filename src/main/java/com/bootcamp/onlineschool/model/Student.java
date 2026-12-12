package com.bootcamp.onlineschool.model;

import java.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
/**
 * Student class demonstrating:
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student extends User{
    // private String studentId;
    // private String name;
    // private String email;
    private int age;
    private double gpa;
    private static final String REQUIRED_DOMAIN = "@school.edu";
    private final List<Course> enrolledCourses = new ArrayList<>();
    
    // Constructor with required fields
    public Student(String studentId, String name, String email, int age) {
        super(studentId, name, email);
        this.gpa = 0.0;
        setAge(age);
    }

    // Constructor with all fields
    public Student(String studentId, String name, String email, double gpa, int age) {
        this(studentId, name, email, age);
        setGpa(gpa);
    }
    
    // Getters and Setters
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age >= 16 && age <= 100) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }
    }

    public String getStudentId() {
        return getId();
    }

    @Override
    public String getRole() {
        return "Student";
    }
    
    // public void setStudentId(String studentId) {
    //     this.studentId = studentId;
    // }
    
    // public String getName() {
    //     return name;
    // }
    
    // public void setName(String name) {
    //     this.name = name;
    // }
    
    // public String getEmail() {
    //     return email;
    // }
    
    // public void setEmail(String email) {
    //     this.email = email;
    // }
    
    public double getGpa() {
        return gpa;
    }
    
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
    }
    
    // Validate email format
    public boolean isValidEmail() {
        if (getEmail() == null) {
            return false;
        }
        String normalized = getEmail().trim();
        return normalized.contains("@") && normalized.contains(".") && normalized.endsWith(REQUIRED_DOMAIN) && normalized.length() > REQUIRED_DOMAIN.length();
    }
    
    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', email='%s', gpa=%.2f, age=%d}",
                getId(), getName(), getEmail(), gpa, age);
    }
    
    // @Override
    // public boolean equals(Object o) {
    //     if (this == o) return true;
    //     if (o == null || getClass() != o.getClass()) return false;
    //     Student student = (Student) o;
    //     return Objects.equals(studentId, student.studentId);
    // }
    
    // @Override
    // public int hashCode() {
    //     return Objects.hash(studentId);
    // }

    /**
     * Enrolls the student in a course.
     *
     * @param course the course to add
     * @return true if enrolled, false if already enrolled in that course
     * @throws IllegalArgumentException if course is null
     */
    public boolean enrollInCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (enrolledCourses.contains(course)) {
            return false;
        }
        enrolledCourses.add(course);
        return true;
    }

    /**
     * Drops a course by its ID.
     *
     * @param courseId the ID of the course to remove
     * @return true if the course was dropped, false if the student wasn't enrolled in it
     */
    public boolean dropCourse(String courseId) {
        return enrolledCourses.removeIf(c -> c.getCourseId().equals(courseId));
    }

    /**
     * @return a read-only view of the enrolled courses
     */
    public List<Course> getEnrolledCourses() {
        return Collections.unmodifiableList(enrolledCourses);
    }

    /**
     * @return the sum of credits across all enrolled courses
     */
    public int getTotalCredits() {
        return enrolledCourses.stream().mapToInt(Course::getCredits).sum();
    }
    /**
     * Calculates a credit-weighted GPA from a map of grades, stores it as this
     * student's GPA, and returns it. Grades are A=4.0, B=3.0, C=2.0, D=1.0, F=0.0
     * (case-insensitive). Entries with an invalid or null grade, or a null course,
     * are skipped. If no valid grades remain, the GPA is 0.0.
     *
     * @param grades map of course to letter grade
     * @return the calculated GPA
     * @throws IllegalArgumentException if the map itself is null
     */
    public double calculateGpa(Map<Course, String> grades) {
        if (grades == null) {
            throw new IllegalArgumentException("Grades cannot be null");
        }

        double totalPoints = 0.0;
        int totalCredits = 0;

        for (Map.Entry<Course, String> entry : grades.entrySet()) {
            Course course = entry.getKey();
            double points = gradeToPoints(entry.getValue());
            if (course == null || points < 0) {
                continue; // skip invalid entries
            }
            totalPoints += points * course.getCredits();
            totalCredits += course.getCredits();
        }

        double result = (totalCredits == 0) ? 0.0 : totalPoints / totalCredits;
        setGpa(result);
        return result;
    }

    /**
     * @return grade points for a letter grade, or -1 if the grade is invalid
     */
    private double gradeToPoints(String grade) {
        if (grade == null) {
            return -1;
        }
        switch (grade.trim().toUpperCase()) {
            case "A": return 4.0;
            case "B": return 3.0;
            case "C": return 2.0;
            case "D": return 1.0;
            case "F": return 0.0;
            default:  return -1;
        }
    }
}
