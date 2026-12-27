package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import java.util.*;
import java.util.stream.Collectors;
import java.util.Collections;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;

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

    public  Student findStudentByEmail(String email) {
        if( email == null || email.trim().isEmpty()){
            return null;
        }
        String normalizedEmail = email.trim();
        for(Student student : students){
            if(student.getEmail() != null && student.getEmail().equalsIgnoreCase(normalizedEmail)){
                return student;
            }
            }
        return null;    
    } 

    public List<Student> findStudentsByGpaRange(double min, double max) {
        if (min > max || students.isEmpty()) {
            return Collections.emptyList();
        }
        return students.stream()
                .filter(student -> student.getGpa() >= min && student.getGpa() <= max)
                .collect(Collectors.toList());
    }

    public List<Student> findStudentsByEmailDomain(String domain) {
        if (domain == null || students.isEmpty()) {
            return Collections.emptyList();
        }
        String normalizedDomain = domain.trim().toLowerCase();
        if (!normalizedDomain.startsWith("@")) {
            normalizedDomain = "@" + normalizedDomain;
        }
        final String targetDomain = normalizedDomain;

        return students.stream()
                .filter(student -> student.getEmail() != null
                        && student.getEmail().toLowerCase().endsWith(targetDomain))
                .collect(Collectors.toList());
    }
    

    public List<Student> getAllStudentsSorted(Comparator<Student> comparator){
        if( comparator == null) {
            throw new IllegalArgumentException("Comparator cannot be null");
        }

        List<Student> sorted = new ArrayList<>(students) ;
            sorted.sort(comparator);
            return sorted;
        }

     public Map<String, Integer> getGpaDistribution() {
       Map<String, Integer> distribution = new LinkedHashMap<>();
       distribution.put("A", 0); 
       distribution.put("B", 0); 
       distribution.put("C", 0); 
       distribution.put("D", 0); 
       distribution.put("F", 0); 

       Map<String, Long> groupedCounts = students.stream()
                  .filter(student -> student != null)
                  .collect(Collectors.groupingBy(
                    student -> classifyGpaBracket(student.getGpa()),
                    Collectors.counting()
                  ));
        groupedCounts.forEach((bracket, count) -> distribution.put(bracket, count.intValue()));
        return distribution;
     }   


    private String classifyGpaBracket(double gpa) {
        if (gpa >= 3.7) {
            return "A";
        }
        if (gpa >= 2.7) {
            return "B";
        }
        if (gpa >= 1.7) {
            return "C";
        }
        if (gpa >= 1.0) {
            return "D";
        }
        return "F";
    }

    public List<Student> getTopStudents(int n) {

        if(n<= 0 || students.isEmpty()){
            return Collections.emptyList();
        }

        return students.stream()
                .filter(student -> student != null)
                .sorted(Comparator.comparingDouble(Student :: getGpa).reversed()
                  .thenComparing(Student :: getName, Comparator.nullsLast(String :: compareToIgnoreCase)))
                  .limit(n)
                  .collect(Collectors.toList());

    }


    public List<Student> getStudentsByGpaPercentile(double percentile) {
        if (percentile < 0.0 || percentile > 100.0 || Double.isNaN(percentile)) {
            throw new IllegalArgumentException("Percentile must be between 0 and 100");
        }
        if (students.isEmpty()) {
            return Collections.emptyList();
        }

        List<Double> sortedGpas = students.stream()
                .filter(student -> student != null)
                .map(Student::getGpa)
                .sorted()
                .collect(Collectors.toList());

        if (sortedGpas.isEmpty()) {
            return Collections.emptyList();
        }

        if (percentile == 100.0) {
            return Collections.emptyList();
        }

        double threshold;
        if (percentile == 0.0) {
            threshold = Double.NEGATIVE_INFINITY;
        } else {
            int index = (int) Math.ceil((percentile / 100.0) * sortedGpas.size()) - 1;
            index = Math.max(0, Math.min(index, sortedGpas.size() - 1));
            threshold = sortedGpas.get(index);
        }

        final double finalThreshold = threshold;
        return students.stream()
                .filter(student -> student != null && student.getGpa() > finalThreshold)
                .sorted(Comparator.comparingDouble(Student::getGpa).reversed()
                        .thenComparing(Student::getName, Comparator.nullsLast(String::compareToIgnoreCase)))
                .collect(Collectors.toList());
    }


    }
