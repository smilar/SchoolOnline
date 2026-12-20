
package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.model.Student;

import java.util.Comparator;

/**
 * Sorts students by GPA descending, then name ascending.
 */
public class StudentGpaNameComparator implements Comparator<Student> {

    private final StudentNameComparator nameComparator =
            new StudentNameComparator();

    @Override
    public int compare(Student s1, Student s2) {
        if (s1 == s2) return 0;
        if (s1 == null) return 1;
        if (s2 == null) return -1;

        int gpaComparison =
                Double.compare(s2.getGpa(), s1.getGpa());

        if (gpaComparison != 0) {
            return gpaComparison;
        }

        return nameComparator.compare(s1, s2);
    }
}
