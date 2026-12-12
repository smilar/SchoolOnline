package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.model.Student;

import java.util.Comparator;

/**
 * Orders students by name, ignoring case. Null students sort first.
 */
public class StudentNameComparator implements Comparator<Student> {

    @Override
    public int compare(Student a, Student b) {
        if (a == b) return 0;
        if (a == null) return -1;
        if (b == null) return 1;
        return a.getName().compareToIgnoreCase(b.getName());
    }
}