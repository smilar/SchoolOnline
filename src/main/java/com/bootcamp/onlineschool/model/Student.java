package com.bootcamp.onlineschool.model;

import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Student class demonstrating:
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student extends User {
    private double gpa;
    private int age;
    private List<Course> enrolledCourses;
    
    // Constructor with required fields
    public Student(String studentId, String name, String email) {
        this(studentId, name , email, 0.0, 17);
        
    }
    
    // Constructor with all fields
    public Student(String studentId, String name, String email, double gpa, int age) {
        super(studentId, name, email);
        this.gpa = gpa;
        setAge(age);
        this.enrolledCourses= new ArrayList<>();
    }

    @Override
    public String getRole(){
      return "Student";
    }
  
    
    // Getters and Setters
    public String getStudentId() {
        return getId();
    }
    
    public void setStudentId(String studentId) {
        setId(studentId);
    }
    
    // public String getName() {
    //     return getName();
    // }
    
    // public void setName(String name) {
    //     setName(name);
    // }
    
    // public String getEmail() {
    //     return getEmail();
    // }
    
    // public void setEmail(String email) {
    //     setEmail(email);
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >=16 && age<=100) {
            this.age = age;
        }
        else {
            throw new IllegalArgumentException("Age must be between 16 and 100");
            }
    }
    
    // Validate email format
    public boolean isValidEmail() {
    String email = getEmail();
    return email != null
            && email.contains("@")
            && email.contains(".")
            && email.toLowerCase().endsWith("@school.edu");
}
    
    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', email='%s', gpa=%.2f, age=%d}", 
                getId(), getName(), getEmail(), gpa, age);
    }

    public void enrollInCourse(Course course) {
    if (course == null) {
        throw new IllegalArgumentException("Course cannot be null");
    }
    if (!enrolledCourses.contains(course)) {
        enrolledCourses.add(course);
    }
}

    public boolean dropCourse(String courseId){
        if(courseId == null) {
            return false;
            }
       return enrolledCourses.removeIf(c -> courseId.equals(c.getCourseId()));
        }

    public List<Course> getEnrolledCourses() {
        return new ArrayList<>(enrolledCourses);        
    }

    public int getTotalCredits() {
        int total =0;
        for(Course course : enrolledCourses){
            total += course.getCredits();
        }
        return total;
    }

public double calculateGpa(Map<Course, String> grades) {
    if (grades == null || grades.isEmpty()) {
        this.gpa = 0.0;
        return this.gpa;
    }

    double weightedPoints = 0.0 ;
    int totalCredits= 0;

    for (Map.Entry<Course, String> entry : grades.entrySet()) {
        Course course = entry.getKey();
        String grade = entry.getValue();

        if (course == null || grade==  null) {
            continue;
        }

        Double gradePoints = gradeToPoints(grade);
        if(gradePoints == null) {
            continue;
        }

        int credits = course.getCredits();
        weightedPoints += gradePoints * credits;
        totalCredits += credits; 
    }

    if (totalCredits == 0){
        this.gpa = 0.0;
        return this.gpa;
    }

    this.gpa = weightedPoints / totalCredits;
    return this.gpa;
}

private Double gradeToPoints(String grade) {
    return switch (grade.trim().toUpperCase()) {
        case "A" -> 4.0;
        case "B" -> 3.0;
        case "C" -> 2.0;
        case "D" -> 1.0;
        case "F" -> 0.0;
        default -> null;
        
    };
}

  
}
