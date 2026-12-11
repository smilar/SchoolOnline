package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.model.Student;
import java.util.Comparator;

public class StudentEmailDomainComparator implements Comparator<Student> {
    private String extractDomain(Student s) {
        if (s == null || s.getEmail() == null || !s.getEmail().contains("@")) {
            return "";
        }
        String email = s.getEmail().toLowerCase().trim();
        return email.substring(email.indexOf('@') + 1);
    }

    @Override
    public int compare(Student s1, Student s2) {
        if (s1 == s2) return 0;
        if (s1 == null) return 1;
        if (s2 == null) return -1;
        int domainCompare = extractDomain(s1).compareTo(extractDomain(s2));
        if (domainCompare != 0) {
            return domainCompare;
        }
        String n1 = s1.getName() == null ? "" : s1.getName().toLowerCase();
        String n2 = s2.getName() == null ? "" : s2.getName().toLowerCase();
        return n1.compareTo(n2);
    }
}