package com.bootcamp.onlineschool.comparator;

import com.bootcamp.onlineschool.model.Student;
import java.util.Comparator;

public class StudentEmailDomainComparator implements Comparator<Student> {

private final StudentNameComparator nameComparator = new StudentNameComparator();

    @Override
    public int compare(Student s1, Student s2){
        if(s1 == s2) return 0;
        if(s1 == null) return 1;
        if(s2 == null) return -1;

       String domain1 = extractDomain(s1.getEmail());
       String domain2 = extractDomain(s2.getEmail());


      int domainComparison; 
      if (domain1 == null && domain2 == null ) {
        domainComparison = 0;
      } else if (domain1 == null ){
        domainComparison = 1;
      } else if (domain2 == null) {
        domainComparison = -1;
      } else {
        domainComparison = domain1.compareToIgnoreCase(domain2);
      }

      if( domainComparison != 0){
        return domainComparison;
      }

      return nameComparator.compare(s1, s2);
    }


    private String extractDomain(String email) {
        if (email == null) return null;
        int atIndex = email.lastIndexOf('@');
        if (atIndex == -1 || atIndex == email.length() - 1) {
            return null;
        }
        return email.substring(atIndex + 1).trim();
    }

}