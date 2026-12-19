package com.bootcamp.onlineschool.service;

import com.bootcamp.onlineschool.TeacherRegistry;
import com.bootcamp.onlineschool.model.Teacher;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer for managing Teacher operations using constructor-injected TeacherRegistry.
 */
@Service
public class TeacherService {

    private final TeacherRegistry teacherRegistry;

    /**
     * Constructs TeacherService with its required TeacherRegistry dependency.
     *
     * @param teacherRegistry the teacher registry bean
     */
    public TeacherService(TeacherRegistry teacherRegistry) {
        this.teacherRegistry = teacherRegistry;
    }

    /**
     * Adds a new teacher after validating non-null input.
     *
     * @param teacher teacher entity to add
     */
    public void addTeacher(Teacher teacher) {
        if (teacher == null) {
            throw new IllegalArgumentException("Teacher cannot be null");
        }
        teacherRegistry.addTeacher(teacher);
    }

    /**
     * Finds a teacher by ID or throws TeacherNotFoundException if absent.
     *
     * @param teacherId teacher identifier
     * @return matching Teacher
     */
    public Teacher findTeacherById(String teacherId) {
        if (teacherId == null || teacherId.isBlank()) {
            throw new TeacherNotFoundException("Teacher not found: " + teacherId);
        }
        Teacher teacher = teacherRegistry.findTeacherById(teacherId);
        if (teacher == null) {
            throw new TeacherNotFoundException("Teacher not found: " + teacherId);
        }
        return teacher;
    }

    /**
     * Returns all registered teachers.
     *
     * @return list of all teachers
     */
    public List<Teacher> getAllTeachers() {
        return teacherRegistry.getAllTeachers();
    }

    /**
     * Finds all teachers in a specific academic department.
     *
     * @param department department name
     * @return list of matching teachers
     */
    public List<Teacher> findTeachersByDepartment(String department) {
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department cannot be null or blank");
        }
        return teacherRegistry.findTeachersByDepartment(department);
    }

    /**
     * Returns teachers with at least the specified years of experience.
     *
     * @param minYears minimum years of experience
     * @return list of experienced teachers
     */
    public List<Teacher> getExperiencedTeachers(int minYears) {
        if (minYears < 0) {
            throw new IllegalArgumentException("Minimum years of experience cannot be negative");
        }
        return teacherRegistry.getExperiencedTeachers(minYears);
    }

    /**
     * Removes a teacher by ID.
     *
     * @param teacherId teacher identifier
     * @return true if removed, false otherwise
     */
    public boolean removeTeacher(String teacherId) {
        return teacherRegistry.removeTeacher(teacherId);
    }

    /**
     * Returns the total count of registered teachers.
     *
     * @return total teachers count
     */
    public int getTotalTeachers() {
        return teacherRegistry.getTeacherCount();
    }

    /**
     * Custom exception thrown when a requested teacher cannot be found.
     */
    public static class TeacherNotFoundException extends RuntimeException {
        /**
         * Creates a TeacherNotFoundException with a descriptive message.
         *
         * @param message error detail
         */
        public TeacherNotFoundException(String message) {
            super(message);
        }
    }
}