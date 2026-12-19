package com.bootcamp.onlineschool.service;

import com.bootcamp.onlineschool.model.Department;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service layer for managing academic departments and their teacher assignments.
 */
@Service
public class DepartmentService {

    private final Map<String, Department> departments = new HashMap<>();

    public Department createDepartment(String id, String name, String head, double budget) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Department ID cannot be null or blank");
        }
        String trimmedId = id.trim();
        if (departments.containsKey(trimmedId)) {
            throw new DepartmentAlreadyExistsException("Department already exists: " + trimmedId);
        }
        Department department = new Department(trimmedId, name, head, budget);
        departments.put(trimmedId, department);
        return department;
    }

    public Department getDepartmentById(String deptId) {
        if (deptId == null || deptId.isBlank()) {
            throw new DepartmentNotFoundException("Department not found: " + deptId);
        }
        Department department = departments.get(deptId.trim());
        if (department == null) {
            throw new DepartmentNotFoundException("Department not found: " + deptId);
        }
        return department;
    }

    public List<Department> getAllDepartments() {
        return new ArrayList<>(departments.values());
    }

    public boolean assignTeacherToDepartment(String deptId, String teacherId) {
        Department department = getDepartmentById(deptId);
        return department.addTeacherId(teacherId);
    }

    public boolean removeTeacherFromDepartment(String deptId, String teacherId) {
        Department department = getDepartmentById(deptId);
        return department.removeTeacherId(teacherId);
    }

    public List<Department> getDepartmentsByBudgetRange(double min, double max) {
        if (min < 0 || max < 0 || min > max) {
            throw new IllegalArgumentException("Invalid budget range: min=" + min + ", max=" + max);
        }
        return departments.values().stream()
                .filter(d -> d.getBudget() >= min && d.getBudget() <= max)
                .toList();
    }

    public double getTotalBudget() {
        return departments.values().stream()
                .mapToDouble(Department::getBudget)
                .sum();
    }

    public boolean deleteDepartment(String deptId) {
        if (deptId == null) {
            return false;
        }
        return departments.remove(deptId.trim()) != null;
    }

    public int getTotalDepartments() {
        return departments.size();
    }

    public void clear() {
        departments.clear();
    }

    public static class DepartmentNotFoundException extends RuntimeException {
        public DepartmentNotFoundException(String message) {
            super(message);
        }
    }

    public static class DepartmentAlreadyExistsException extends RuntimeException {
        public DepartmentAlreadyExistsException(String message) {
            super(message);
        }
    }
}