
package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.model.Student;

import java.util.Comparator;

/**
 * Sorts students by name alphabetically, ignoring case.
 * Null names and students are placed last.
 */
public class StudentNameComparator implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        if (s1 == s2) return 0;
        if (s1 == null) return 1;
        if (s2 == null) return -1;

        return Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)
                .compare(s1.getName(), s2.getName());
    }
}
