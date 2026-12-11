package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import java.util.*;
import java.util.stream.Collectors;

/**
 * StudentRegistry class demonstrating:
 * - Collections (ArrayList, HashMap)
 * - Iteration (for-each, Iterator)
 * - Streams API
 * - Lambda expressions
 * - Sorting
 */
public class StudentRegistry {
    private List<Student> students;
    private Map<String, Student> studentMap;
    
    public StudentRegistry() {
        this.students = new ArrayList<>();
        this.studentMap = new HashMap<>();
    }
    
    /**
     * Add a student to the registry
     */
    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (!student.isValidEmail()) {
            throw new IllegalArgumentException("Invalid email format");
        }
        students.add(student);
        studentMap.put(student.getStudentId(), student);
    }
    
    /**
     * Remove a student by ID
     */
    public boolean removeStudent(String studentId) {
        Student student = studentMap.remove(studentId);
        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }
    
    /**
     * Find a student by ID
     */
    public Student findStudentById(String studentId) {
        return studentMap.get(studentId);
    }
    
    /**
     * Find students by name (partial match)
     */
    public List<Student> findStudentsByName(String name) {
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    /**
     * Get all students sorted by name
     */
    public List<Student> getAllStudentsSortedByName() {
        return students.stream()
                .sorted(Comparator.comparing(Student::getName))
                .collect(Collectors.toList());
    }
    
    /**
     * Get all students sorted by GPA (descending)
     */
    public List<Student> getAllStudentsSortedByGpa() {
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getGpa).reversed())
                .collect(Collectors.toList());
    }
    
    /**
     * Get students with GPA above threshold
     */
    public List<Student> getStudentsWithHighGpa(double threshold) {
        return students.stream()
                .filter(s -> s.getGpa() >= threshold)
                .collect(Collectors.toList());
    }
    
    /**
     * Display all students
     */
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in registry");
            return;
        }
        students.forEach(System.out::println);
    }
    
    /**
     * Get total number of students
     */
    public int getStudentCount() {
        return students.size();
    }
    
    /**
     * Get average GPA
     */
    public double getAverageGpa() {
        if (students.isEmpty()) {
            return 0.0;
        }
        return students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0);
    }
    
    /**
     * Clear all students
     */
    public void clear() {
        students.clear();
        studentMap.clear();
    }

    public Student findStudentByEmail(String email) {
    if (email == null || email.isBlank()) {
        return null;
    }
    String target = email.trim().toLowerCase();
    return students.stream()
            .filter(s -> s.getEmail() != null && s.getEmail().toLowerCase().equals(target))
            .findFirst()
            .orElse(null);
}

public List<Student> findStudentsByGpaRange(double min, double max) {
    if (min > max) {
        throw new IllegalArgumentException("Min GPA cannot be greater than max GPA");
    }
    return students.stream()
            .filter(s -> s.getGpa() >= min && s.getGpa() <= max)
            .collect(Collectors.toList());
}

public List<Student> findStudentsByEmailDomain(String domain) {
    if (domain == null || domain.isBlank()) {
        return List.of();
    }
    String normalizedDomain = domain.trim().toLowerCase();
    if (!normalizedDomain.startsWith("@")) {
        normalizedDomain = "@" + normalizedDomain;
    }
    final String targetDomain = normalizedDomain;
    return students.stream()
            .filter(s -> s.getEmail() != null && s.getEmail().toLowerCase().endsWith(targetDomain))
            .collect(Collectors.toList());
}

public List<Student> getAllStudentsSorted(Comparator<Student> comparator) {
    Objects.requireNonNull(comparator, "Comparator cannot be null");
    return students.stream()
            .sorted(comparator)
            .collect(Collectors.toList());
}

public Map<String, Integer> getGpaDistribution() {
    Map<String, Integer> distribution = new LinkedHashMap<>();
    distribution.put("A", 0);
    distribution.put("B", 0);
    distribution.put("C", 0);
    distribution.put("D", 0);
    distribution.put("F", 0);

    for (Student s : students) {
        double g = s.getGpa();
        String bucket;
        if (g >= 3.7 && g <= 4.0) bucket = "A";
        else if (g >= 2.7) bucket = "B";
        else if (g >= 1.7) bucket = "C";
        else if (g >= 1.0) bucket = "D";
        else bucket = "F";
        distribution.computeIfPresent(bucket, (k, v) -> v + 1);
    }
    return distribution;
}

public List<Student> getTopStudents(int n) {
    if (n <= 0 || students.isEmpty()) {
        return List.of();
    }
    return students.stream()
            .sorted(Comparator.comparingDouble(Student::getGpa).reversed())
            .limit(n)
            .collect(Collectors.toList());
}

public List<Student> getStudentsByGpaPercentile(double percentile) {
    if (percentile < 0.0 || percentile > 100.0) {
        throw new IllegalArgumentException("Percentile must be between 0 and 100");
    }
    if (students.isEmpty()) {
        return List.of();
    }
    List<Double> sortedGpas = students.stream()
            .map(Student::getGpa)
            .sorted()
            .toList();

    int index = (int) Math.ceil((percentile / 100.0) * sortedGpas.size()) - 1;
    index = Math.max(0, Math.min(index, sortedGpas.size() - 1));
    double cutoff = sortedGpas.get(index);

    return students.stream()
            .filter(s -> s.getGpa() >= cutoff)
            .collect(Collectors.toList());
}
}
