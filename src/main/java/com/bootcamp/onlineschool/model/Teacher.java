package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Teacher extends User {
    private String department;
    private List<Course> coursesTaught;

    public Teacher(String id, String name, String email, String department) {
        super(id, name, email);
        this.department = department;
        this.coursesTaught = new ArrayList<>();
    }

    @Override
    public String getRole() {
        return "Teacher";
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public boolean assignCourse(Course course) {
        if (course == null || coursesTaught.contains(course)) {
            return false;
        }
        return coursesTaught.add(course);
    }

    public boolean removeCourse(String courseId) {
        if (courseId == null) {
            return false;
        }
        return coursesTaught.removeIf(c -> courseId.equals(c.getCourseId()));
    }

    public List<Course> getCoursesTaught() {
        return Collections.unmodifiableList(coursesTaught);
    }

    @Override
    public String toString() {
        return String.format("Teacher{id='%s', name='%s', email='%s', department='%s', coursesCount=%d}",
                getId(), getName(), getEmail(), department, coursesTaught.size());
    }
}