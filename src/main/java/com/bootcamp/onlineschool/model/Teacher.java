
package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.List;

public class Teacher extends User {

    private String department;
    private List<Course> coursesTaught = new ArrayList<>();

    public Teacher(String id, String name, String email, String department) {
        super(id, name, email);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String getRole() {
        return "Teacher";
    }

    public void assignCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }

        if (!coursesTaught.contains(course)) {
            coursesTaught.add(course);
        }
    }

    public void removeCourse(String courseId) {
        coursesTaught.removeIf(
                course -> course.getCourseId().equals(courseId)
        );
    }

    public List<Course> getCoursesTaught() {
        return new ArrayList<>(coursesTaught);
    }
}
