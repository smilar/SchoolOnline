package com.bootcamp.onlineschool.model;

import java.util.Objects;

/**
 * Student class demonstrating:
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student {
    private String studentId;
    private String name;
    private String email;
    private int age;
    private double gpa;

    // Constructor with required fields
    public Student(String studentId, String name, String email, int age) {
        this(studentId, name, email, age, 0.0);
    }

    // Constructor with all fields
    public Student(String studentId, String name, String email, int age,double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        setAge(age); // Use setter to validate age
        setGpa(gpa); // Use setter to validate GPA
    }

    // Getters and Setters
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

    // Validate email format
    public boolean isValidEmail() {
        return email != null && email.contains("@") && email.contains(".") && email.endsWith("@school.edu");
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
    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', email='%s', age=%d, gpa=%.2f}",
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
