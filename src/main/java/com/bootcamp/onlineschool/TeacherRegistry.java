package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Teacher;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * In-memory registry for managing Teacher entities using a HashMap.
 */
public class TeacherRegistry {
    private final Map<String, Teacher> teachers;

    /**
     * Creates an empty TeacherRegistry.
     */
    public TeacherRegistry() {
        this.teachers = new HashMap<>();
    }

    /**
     * Adds a teacher to the registry.
     *
     * @param teacher the teacher to add
     */
    public void addTeacher(Teacher teacher) {
        if (teacher == null) {
            throw new IllegalArgumentException("Teacher cannot be null");
        }
        teachers.put(teacher.getId(), teacher);
    }

    /**
     * Finds a teacher by their unique ID.
     *
     * @param teacherId teacher identifier
     * @return matching Teacher, or null if not found
     */
    public Teacher findTeacherById(String teacherId) {
        if (teacherId == null) {
            return null;
        }
        return teachers.get(teacherId);
    }

    /**
     * Returns a list of all registered teachers.
     *
     * @return list of all teachers
     */
    public List<Teacher> getAllTeachers() {
        return new ArrayList<>(teachers.values());
    }

    /**
     * Removes a teacher by ID.
     *
     * @param teacherId teacher identifier
     * @return true if removed, false if not found
     */
    public boolean removeTeacher(String teacherId) {
        if (teacherId == null) {
            return false;
        }
        return teachers.remove(teacherId) != null;
    }

    /**
     * Finds all teachers belonging to the given department (case-insensitive).
     *
     * @param department department name
     * @return list of matching teachers
     */
    public List<Teacher> findTeachersByDepartment(String department) {
        if (department == null || department.isBlank()) {
            return Collections.emptyList();
        }
        return teachers.values().stream()
                .filter(t -> t.getDepartment().equalsIgnoreCase(department.trim()))
                .toList();
    }

    /**
     * Returns teachers whose years of experience are greater than or equal to the threshold.
     *
     * @param minYears minimum years of experience
     * @return list of experienced teachers
     */
    public List<Teacher> getExperiencedTeachers(int minYears) {
        if (minYears < 0) {
            throw new IllegalArgumentException("Minimum years of experience cannot be negative");
        }
        return teachers.values().stream()
                .filter(t -> t.getYearsOfExperience() >= minYears)
                .toList();
    }

    /**
     * Returns the total number of teachers in the registry.
     *
     * @return teacher count
     */
    public int getTeacherCount() {
        return teachers.size();
    }

    /**
     * Removes all teachers from the registry.
     */
    public void clear() {
        teachers.clear();
    }
}