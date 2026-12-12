package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.model.Student;

import java.util.Comparator;

/**
 * orders students by email domain, case insensitive, then by name.
 * a missing or malformed email counts as an empty domain and sorts first.
 * null students are sortd first.
 */
public class StudentEmailDomainComparator implements Comparator<Student> {

    private final StudentNameComparator nameComparator = new StudentNameComparator();

    @Override
    public int compare(Student a, Student b) {
        if (a == b) return 0;
        if (a == null) return -1;
        if (b == null) return 1;

        int byDomain = domainOf(a).compareToIgnoreCase(domainOf(b));
        if (byDomain != 0) {
            return byDomain;
        }
        return nameComparator.compare(a, b);
    }

    private String domainOf(Student student) {
        String email = student.getEmail();
        if (email == null) {
            return "";
        }
        int at = email.lastIndexOf('@');
        return at < 0 ? "" : email.substring(at + 1).trim();
    }
}