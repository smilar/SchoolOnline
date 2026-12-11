package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.model.Student;
import java.util.Comparator;

public class StudentGpaNameComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        if (s1 == s2) return 0;
        if (s1 == null) return 1;
        if (s2 == null) return -1;
        int gpaCompare = Double.compare(s2.getGpa(), s1.getGpa());
        if (gpaCompare != 0) {
            return gpaCompare;
        }
        String n1 = s1.getName() == null ? "" : s1.getName().toLowerCase();
        String n2 = s2.getName() == null ? "" : s2.getName().toLowerCase();
        return n1.compareTo(n2);
    }
}