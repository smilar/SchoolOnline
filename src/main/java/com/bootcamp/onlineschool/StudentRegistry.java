package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import java.util.*;
import java.util.stream.Collectors;
import com.bootcamp.onlineschool.comparator.StudentGpaNameComparator;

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

    /**
     * Find student by email (case insensitive)
     * @param email the email to search for
     * @return the matching student, or null if null or blank
     */

    public Student findStudentByEmail(String email) {
    if (email == null || email.trim().isEmpty()) {
        return null;
    }
    String target = email.trim();
    return students.stream()
            .filter(s -> s.getEmail() != null && s.getEmail().equalsIgnoreCase(target))
            .findFirst()
            .orElse(null);
    }
    /**
     * Finds students whose GPA is within the given range, boundaries included.
     *
     * @param min the lowest GPA to include
     * @param max the highest GPA to include
     * @return matching students, or an empty list if none match or min > max
     */
    public List<Student> findStudentsByGpaRange(double min, double max) {
        return students.stream()
                .filter(s -> s.getGpa() >= min && s.getGpa() <= max)
                .collect(Collectors.toList());
    }

    /**
     * Finds students whose email domain matches exactly (case-insensitive).
     * A leading "@" in the domain is ignored, so "school.edu" and "@school.edu" are equivalent.
     *
     * @param domain the domain to match, e.g. "school.edu"
     * @return matching students, or an empty list if none match or domain is null/blank
     */
    public List<Student> findStudentsByEmailDomain(String domain) {
        if (domain == null || domain.trim().isEmpty()) {
            return new ArrayList<>();
        }
        String target = domain.trim().toLowerCase();
        if (target.startsWith("@")) {
            target = target.substring(1);
        }
        final String wanted = target; // lambdas need an effectively final variable

        return students.stream()
                .filter(s -> s.getEmail() != null)
                .filter(s -> {
                    String email = s.getEmail().trim().toLowerCase();
                    int at = email.lastIndexOf('@');
                    return at >= 0 && email.substring(at + 1).equals(wanted);
                })
                .collect(Collectors.toList());
    }
    /**
     * Returns all students sorted with the given comparator. The registry itself
     * is not modified.
     *
     * @param comparator the ordering to use
     * @return a new sorted list
     * @throws IllegalArgumentException if comparator is null
     */
    public List<Student> getAllStudentsSorted(Comparator<Student> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator cannot be null");
        }
        return students.stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    /**
     * Counts students per letter-grade band. Bands: A (3.7 and up), B (2.7 to below 3.7),
     * C (1.7 to below 2.7), D (1.0 to below 1.7), F (below 1.0). Every band is always
     * present in the result, with a count of 0 if nobody falls in it.
     *
     * @return map of letter to student count, ordered A, B, C, D, F
     */
    public Map<String, Integer> getGpaDistribution() {
        Map<String, Integer> distribution = new LinkedHashMap<>();
        for (String band : new String[] {"A", "B", "C", "D", "F"}) {
            distribution.put(band, 0);
        }
        students.stream()
                .map(s -> bandOf(s.getGpa()))
                .forEach(band -> distribution.merge(band, 1, Integer::sum));
        return distribution;
    }

    private String bandOf(double gpa) {
        if (gpa >= 3.7) return "A";
        if (gpa >= 2.7) return "B";
        if (gpa >= 1.7) return "C";
        if (gpa >= 1.0) return "D";
        return "F";
    }

    /**
     * Returns the top N students by GPA, highest first. Ties are broken by name
     * (A to Z), so the result is always the same for the same data.
     *
     * @param n how many students to return
     * @return up to n students; fewer if the registry is smaller, empty if n is 0
     * @throws IllegalArgumentException if n is negative
     */
    public List<Student> getTopStudents(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n cannot be negative");
        }
        return students.stream()
                .sorted(new StudentGpaNameComparator())
                .limit(n)
                .collect(Collectors.toList());
    }

    /**
     * Returns students at or above the given percentile. A student's percentile
     * is the percentage of students in the registry with a strictly lower GPA.
     * So the 0th percentile returns everyone, the 50th returns students with at
     * least half the registry below them, and the 100th returns nobody, because
     * no one can have 100% of students below them.
     *
     * @param percentile a value from 0 to 100
     * @return matching students, or an empty list if the registry is empty
     * @throws IllegalArgumentException if percentile is outside 0 to 100
     */
    public List<Student> getStudentsByGpaPercentile(double percentile) {
        if (percentile < 0 || percentile > 100) {
            throw new IllegalArgumentException("Percentile must be between 0 and 100");
        }
        int total = students.size();
        return students.stream()
                .filter(s -> {
                    long lower = students.stream().filter(o -> o.getGpa() < s.getGpa()).count();
                    return (lower * 100.0 / total) >= percentile;
                })
                .collect(Collectors.toList());
    }
}
