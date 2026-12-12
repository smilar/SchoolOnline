package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.model.Student;

import java.util.Comparator;

/**
 * Orders students by GPA (highest first), then by name (A to Z, ignoring case).
 * Null students sort first.
 */
public class StudentGpaNameComparator implements Comparator<Student> {

    private final StudentNameComparator nameComparator = new StudentNameComparator();

    @Override
    public int compare(Student a, Student b) {
        if (a == b) return 0;
        if (a == null) return -1;
        if (b == null) return 1;

        int byGpa = Double.compare(b.getGpa(), a.getGpa()); // b first = descending
        if (byGpa != 0) {
            return byGpa;
        }
        return nameComparator.compare(a, b);
    }
}