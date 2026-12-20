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
     * Find a student by email (case-insensitive)
     */
    public Student findStudentByEmail(String email) {
        if (email == null || email.isBlank()) {
            return null;
        }

        for (Student student : students) {
            if (student.getEmail() != null
                    && student.getEmail().equalsIgnoreCase(email)) {
                return student;
            }
        }

        return null;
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
     * Returns all students sorted using the provided comparator.
     *
     * @param comparator custom comparator used for sorting
     * @return a new sorted list of students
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
     * Get students with GPA above threshold
     */
    public List<Student> getStudentsWithHighGpa(double threshold) {
        return students.stream()
                .filter(s -> s.getGpa() >= threshold)
                .collect(Collectors.toList());
    }
    /**
     * Find students within a GPA range (inclusive).
     *
     * @param min minimum GPA
     * @param max maximum GPA
     * @return list of students within the specified range
     */
    public List<Student> findStudentsByGpaRange(double min, double max) {
        if (min > max) {
            return new ArrayList<>();
        }

        return students.stream()
                .filter(s -> s.getGpa() >= min && s.getGpa() <= max)
                .collect(Collectors.toList());
    }
    /**
     * Find students by exact email domain (case-sensitive).
     *
     * @param domain email domain to search for
     * @return list of students matching the domain
     */
    public List<Student> findStudentsByEmailDomain(String domain) {
        if (domain == null || domain.isBlank()) {
            return new ArrayList<>();
        }

        return students.stream()
                .filter(s -> {
                    String email = s.getEmail();

                    if (email == null) {
                        return false;
                    }

                    int atIndex = email.lastIndexOf('@');

                    return atIndex >= 0
                            && email.substring(atIndex + 1).equals(domain);
                })
                .collect(Collectors.toList());
    }



    /**
     * Returns the number of students in each GPA category.
     *
     * @return map containing counts for A, B, C, D, and F
     */
    public Map<String, Integer> getGpaDistribution() {
        Map<String, Integer> counts = students.stream()
                .collect(Collectors.groupingBy(
                        student -> getGpaCategory(student.getGpa()),
                        LinkedHashMap::new,
                        Collectors.summingInt(student -> 1)
                ));

        Map<String, Integer> distribution = new LinkedHashMap<>();
        distribution.put("A", counts.getOrDefault("A", 0));
        distribution.put("B", counts.getOrDefault("B", 0));
        distribution.put("C", counts.getOrDefault("C", 0));
        distribution.put("D", counts.getOrDefault("D", 0));
        distribution.put("F", counts.getOrDefault("F", 0));

        return distribution;
    }

    /**
     * Returns the GPA category for a given GPA.
     */
    private String getGpaCategory(double gpa) {
        if (gpa >= 3.7) {
            return "A";
        } else if (gpa >= 2.7) {
            return "B";
        } else if (gpa >= 1.7) {
            return "C";
        } else if (gpa >= 1.0) {
            return "D";
        } else {
            return "F";
        }
    }

    /**
     * Returns the top N students by GPA.
     * Students tied at the cutoff GPA are all included.
     *
     * @param n number of top students
     * @return list of top students sorted by GPA descending
     */
    public List<Student> getTopStudents(int n) {
        if (n <= 0 || students.isEmpty()) {
            return new ArrayList<>();
        }

        List<Student> sortedStudents = students.stream()
                .sorted(Comparator.comparingDouble(Student::getGpa).reversed())
                .collect(Collectors.toList());

        if (n >= sortedStudents.size()) {
            return sortedStudents;
        }

        double cutoffGpa = sortedStudents.get(n - 1).getGpa();

        return sortedStudents.stream()
                .filter(student -> student.getGpa() >= cutoffGpa)
                .collect(Collectors.toList());
    }

    /**
     * Returns students whose GPA is at or above the given percentile.
     * The percentile threshold is calculated using linear interpolation.
     *
     * @param percentile percentile value between 0 and 100
     * @return students sorted by GPA descending
     */
    public List<Student> getStudentsByGpaPercentile(double percentile) {
        if (Double.isNaN(percentile) || percentile < 0 || percentile > 100) {
            throw new IllegalArgumentException(
                    "Percentile must be between 0 and 100"
            );
        }

        if (students.isEmpty()) {
            return new ArrayList<>();
        }

        List<Double> sortedGpas = students.stream()
                .map(Student::getGpa)
                .sorted()
                .collect(Collectors.toList());

        double position = percentile / 100.0 * (sortedGpas.size() - 1);

        int lowerIndex = (int) Math.floor(position);
        int upperIndex = (int) Math.ceil(position);

        double lowerGpa = sortedGpas.get(lowerIndex);
        double upperGpa = sortedGpas.get(upperIndex);

        double threshold = lowerGpa
                + (upperGpa - lowerGpa) * (position - lowerIndex);

        return students.stream()
                .filter(student -> student.getGpa() >= threshold)
                .sorted(Comparator.comparingDouble(Student::getGpa).reversed())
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
}
