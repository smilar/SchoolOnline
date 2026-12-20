
package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.model.Student;

import java.util.Comparator;

/**
 * Sorts students by email domain, then by name.
 * Null or invalid email domains are placed last.
 */
public class StudentEmailDomainComparator implements Comparator<Student> {

    private static final Comparator<String> STRING_COMPARATOR =
            Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER);

    @Override
    public int compare(Student s1, Student s2) {
        if (s1 == s2) return 0;
        if (s1 == null) return 1;
        if (s2 == null) return -1;

        String domain1 = getEmailDomain(s1.getEmail());
        String domain2 = getEmailDomain(s2.getEmail());

        int domainComparison =
                STRING_COMPARATOR.compare(domain1, domain2);

        if (domainComparison != 0) {
            return domainComparison;
        }

        return STRING_COMPARATOR.compare(
                s1.getName(), s2.getName()
        );
    }

    private String getEmailDomain(String email) {
        if (email == null) {
            return null;
        }

        int atIndex = email.lastIndexOf('@');

        if (atIndex <= 0 || atIndex == email.length() - 1) {
            return null;
        }

        return email.substring(atIndex + 1);
    }
}
