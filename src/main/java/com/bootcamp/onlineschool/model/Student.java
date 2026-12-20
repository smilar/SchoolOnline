package com.bootcamp.onlineschool.model;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/**
 * Student class demonstrating:
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - Input validation
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student extends User {
    private List<Course> enrolledCourses = new ArrayList<>();

    private double gpa;
    private int age;

    // Constructor with required fields
    public Student(String studentId, String name, String email, int age) {
        super(studentId, name, email);
        this.gpa = 0.0;
        setAge(age);
    }

    // Constructor with all fields
    public Student(String studentId, String name, String email, double gpa, int age) {
        super(studentId, name, email);
        this.gpa = gpa;
        setAge(age);
    }

    // Getters and Setters

    public String getStudentId() {
        return getId();
    }

    public void setStudentId(String studentId) {
        setId(studentId);
    }

    @Override
    public String getRole() {
        return "Student";
    }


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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 16 && age <= 100) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }
    }

    public boolean isValidEmail() {
        String email = getEmail();

        return email != null
                && email.contains("@")
                && email.contains(".")
                && email.endsWith("@school.edu");
    }
    @Override
    public String toString() {
        return String.format(
                "Student{id='%s', name='%s', email='%s', gpa=%.2f, age=%d, enrolledCourses=%s}",
                getId(), getName(), getEmail(), gpa, age, enrolledCourses
        );
    }


    public void enrollInCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }

        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }

    public void dropCourse(String courseId) {
        enrolledCourses.removeIf(
                course -> course.getCourseId().equals(courseId)
        );
    }

    public List<Course> getEnrolledCourses() {
        return new ArrayList<>(enrolledCourses);
    }

    public int getTotalCredits() {
        return enrolledCourses.stream()
                .mapToInt(Course::getCredits)
                .sum();
    }

    public void calculateGpa(Map<Course, String> grades) {
        if (grades == null) {
            throw new IllegalArgumentException("Grades cannot be null");
        }

        if (grades.isEmpty()) {
            setGpa(0.0);
            return;
        }

        double totalPoints = 0.0;
        int totalCredits = 0;

        for (Map.Entry<Course, String> entry : grades.entrySet()) {
            Course course = entry.getKey();
            String grade = entry.getValue();

            if (course == null) {
                throw new IllegalArgumentException("Course cannot be null");
            }

            if (grade == null) {
                throw new IllegalArgumentException("Grade cannot be null");
            }

            double gradePoints;

            switch (grade.trim().toUpperCase()) {
                case "A":
                    gradePoints = 4.0;
                    break;
                case "B":
                    gradePoints = 3.0;
                    break;
                case "C":
                    gradePoints = 2.0;
                    break;
                case "D":
                    gradePoints = 1.0;
                    break;
                case "F":
                    gradePoints = 0.0;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid grade: " + grade);
            }

            int credits = course.getCredits();

            if (credits <= 0) {
                throw new IllegalArgumentException("Course credits must be positive");
            }

            totalPoints += gradePoints * credits;
            totalCredits += credits;
        }

        setGpa(totalPoints / totalCredits);
    }

}