package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Student {
    private static final Map<String, Double> GRADE_POINTS = Map.of(
            "A", 4.0,
            "B", 3.0,
            "C", 2.0,
            "D", 1.0,
            "F", 0.0
    );

    private String studentId;
    private String name;
    private String email;
    private double gpa;
    private int age;
    private List<Course> enrolledCourses;

    public Student(String studentId, String name, String email) {
        this(studentId, name, email, 0.0, 18);
    }

    public Student(String studentId, String name, String email, double gpa) {
        this(studentId, name, email, gpa, 18);
    }

    public Student(String studentId, String name, String email, double gpa, int age) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        setGpa(gpa);
        setAge(age);
        this.enrolledCourses = new ArrayList<>();
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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
        if (email == null || email.isBlank()) {
            return false;
        }
        String normalized = email.trim().toLowerCase();
        return normalized.contains("@")
                && normalized.contains(".")
                && normalized.endsWith("@school.edu");
    }

    public boolean enrollInCourse(Course course) {
        if (course == null || enrolledCourses.contains(course)) {
            return false;
        }
        return enrolledCourses.add(course);
    }

    public boolean dropCourse(String courseId) {
        if (courseId == null) {
            return false;
        }
        return enrolledCourses.removeIf(c -> courseId.equals(c.getCourseId()));
    }

    public List<Course> getEnrolledCourses() {
        return Collections.unmodifiableList(enrolledCourses);
    }

    public int getTotalCredits() {
        return enrolledCourses.stream()
                .mapToInt(Course::getCredits)
                .sum();
    }

    public double calculateGpa(Map<Course, String> grades) {
        if (grades == null || grades.isEmpty()) {
            this.gpa = 0.0;
            return this.gpa;
        }

        double weightedPointsSum = 0.0;
        int totalCredits = 0;

        for (Map.Entry<Course, String> entry : grades.entrySet()) {
            Course course = entry.getKey();
            String grade = entry.getValue();
            if (course == null || grade == null) {
                continue;
            }
            Double points = GRADE_POINTS.get(grade.trim().toUpperCase());
            if (points == null) {
                throw new IllegalArgumentException("Invalid grade: " + grade);
            }
            weightedPointsSum += points * course.getCredits();
            totalCredits += course.getCredits();
        }

        this.gpa = totalCredits == 0 ? 0.0 : weightedPointsSum / totalCredits;
        return this.gpa;
    }

    @Override
    public String toString() {
        return String.format(java.util.Locale.US,
                "Student{id='%s', name='%s', email='%s', age=%d, gpa=%.2f}",
                studentId, name, email, age, gpa);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(studentId, student.studentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }
}