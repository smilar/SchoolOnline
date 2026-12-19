package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Represents an academic department with a budget and assigned teacher IDs.
 */
public class Department {
    private String id;
    private String name;
    private String head;
    private double budget;
    private final List<String> teacherIds;

    /**
     * Constructs a Department with validated fields.
     *
     * @param id     unique department identifier
     * @param name   department name
     * @param head   department head (teacher name)
     * @param budget non-negative department budget
     */
    public Department(String id, String name, String head, double budget) {
        setId(id);
        setName(name);
        setHead(head);
        setBudget(budget);
        this.teacherIds = new ArrayList<>();
    }

    /**
     * Adds a teacher ID to the department if not already assigned.
     *
     * @param teacherId non-null, non-blank teacher identifier
     * @return true if added, false if already assigned
     */
    public boolean addTeacherId(String teacherId) {
        if (teacherId == null || teacherId.isBlank()) {
            throw new IllegalArgumentException("Teacher ID cannot be null or blank");
        }
        String trimmedId = teacherId.trim();
        if (teacherIds.contains(trimmedId)) {
            return false;
        }
        return teacherIds.add(trimmedId);
    }

    /**
     * Removes a teacher ID from the department.
     *
     * @param teacherId teacher identifier to remove
     * @return true if removed, false otherwise
     */
    public boolean removeTeacherId(String teacherId) {
        if (teacherId == null) {
            return false;
        }
        return teacherIds.remove(teacherId.trim());
    }

    /**
     * Returns the number of teachers assigned to this department.
     *
     * @return assigned teacher count
     */
    public int getTeacherCount() {
        return teacherIds.size();
    }

    /**
     * Checks whether a given expense amount is within the department's budget.
     *
     * @param amount expense amount to check
     * @return true if 0 <= amount <= budget, false otherwise
     */
    public boolean isWithinBudget(double amount) {
        return amount >= 0 && amount <= budget;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Department ID cannot be null or blank");
        }
        this.id = id.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Department name cannot be null or blank");
        }
        this.name = name.trim();
    }

    public String getHead() {
        return head;
    }

    public void setHead(String head) {
        if (head == null || head.isBlank()) {
            throw new IllegalArgumentException("Department head cannot be null or blank");
        }
        this.head = head.trim();
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        if (budget < 0) {
            throw new IllegalArgumentException("Department budget cannot be negative");
        }
        this.budget = budget;
    }

    public List<String> getTeacherIds() {
        return Collections.unmodifiableList(teacherIds);
    }

    @Override
    public String toString() {
        return String.format(
                "Department{id='%s', name='%s', head='%s', budget=%.2f, teacherCount=%d}",
                id, name, head, budget, teacherIds.size());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Department that = (Department) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}