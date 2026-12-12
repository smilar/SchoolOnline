package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import com.bootcamp.onlineschool.comparator.StudentGpaNameComparator;
import com.bootcamp.onlineschool.comparator.StudentNameComparator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for StudentRegistry class
 * Demonstrates:
 * - Testing collections
 * - Testing search and filter operations
 * - Testing sorting
 * - Testing edge cases
 */
@DisplayName("StudentRegistry Class Tests")
public class StudentRegistryTest {
    
    private StudentRegistry registry;
    private Student student1;
    private Student student2;
    private Student student3;
    
    @BeforeEach
    public void setUp() {
        registry = new StudentRegistry();
        student1 = new Student("STU001", "Alice Johnson", "alice@school.edu", 3.8, 20);
        student2 = new Student("STU002", "Bob Smith", "bob@school.edu", 3.5, 22);
        student3 = new Student("STU003", "Charlie Brown", "charlie@school.edu", 3.9, 19);
    }
    
    @Test
    @DisplayName("Should add students to registry")
    public void testAddStudent() {
        registry.addStudent(student1);
        assertEquals(1, registry.getStudentCount());
        
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
    }
    
    @Test
    @DisplayName("Should throw exception when adding null student")
    public void testAddNullStudent() {
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(null));
    }
    
    @Test
    @DisplayName("Should throw exception when adding student with invalid email")
    public void testAddStudentWithInvalidEmail() {
        Student invalidStudent = new Student("STU004", "Invalid", "invalid-email", 20);
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(invalidStudent));
    }
    
    @Test
    @DisplayName("Should find student by ID")
    public void testFindStudentById() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        
        Student found = registry.findStudentById("STU001");
        assertNotNull(found);
        assertEquals("Alice Johnson", found.getName());
        
        Student notFound = registry.findStudentById("STU999");
        assertNull(notFound);
    }
    
    @Test
    @DisplayName("Should find students by name")
    public void testFindStudentsByName() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> results = registry.findStudentsByName("Charlie");
        assertEquals(1, results.size());
        assertEquals("Charlie Brown", results.get(0).getName());
        
        List<Student> allResults = registry.findStudentsByName("a");
        assertEquals(2, allResults.size()); // Alice and Charlie
    }
    
    @Test
    @DisplayName("Should remove student from registry")
    public void testRemoveStudent() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
        
        boolean removed = registry.removeStudent("STU001");
        assertTrue(removed);
        assertEquals(1, registry.getStudentCount());
        
        boolean notRemoved = registry.removeStudent("STU999");
        assertFalse(notRemoved);
    }
    
    @Test
    @DisplayName("Should sort students by name")
    public void testSortByName() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> sorted = registry.getAllStudentsSortedByName();
        assertEquals(3, sorted.size());
        assertEquals("Alice Johnson", sorted.get(0).getName());
        assertEquals("Bob Smith", sorted.get(1).getName());
        assertEquals("Charlie Brown", sorted.get(2).getName());
    }
    
    @Test
    @DisplayName("Should sort students by GPA descending")
    public void testSortByGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> sorted = registry.getAllStudentsSortedByGpa();
        assertEquals(3, sorted.size());
        assertEquals(3.9, sorted.get(0).getGpa());
        assertEquals(3.8, sorted.get(1).getGpa());
        assertEquals(3.5, sorted.get(2).getGpa());
    }
    
    @Test
    @DisplayName("Should filter students by GPA threshold")
    public void testGetStudentsWithHighGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> highGpa = registry.getStudentsWithHighGpa(3.7);
        assertEquals(2, highGpa.size());
        
        List<Student> veryHighGpa = registry.getStudentsWithHighGpa(3.9);
        assertEquals(1, veryHighGpa.size());
    }
    
    @Test
    @DisplayName("Should calculate average GPA")
    public void testGetAverageGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        double average = registry.getAverageGpa();
        assertEquals((3.8 + 3.5 + 3.9) / 3, average, 0.01);
    }
    
    @Test
    @DisplayName("Should return 0 average GPA for empty registry")
    public void testGetAverageGpaEmpty() {
        assertEquals(0.0, registry.getAverageGpa());
    }
    
    @Test
    @DisplayName("Should clear all students")
    public void testClear() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
        
        registry.clear();
        assertEquals(0, registry.getStudentCount());
    }

    @Test
    @DisplayName("Should reject student with non-school email domain")
    public void testAddStudentWithWrongDomain() {
        Student gmailStudent = new Student("STU005", "Gmail User", "user@gmail.com", 20);
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(gmailStudent));
        assertEquals(0, registry.getStudentCount());
    }

    @Test
    @DisplayName("Should find student by exact email")
    public void testFindStudentByEmailExact() {
        registry.addStudent(student1);
        registry.addStudent(student2);

        Student found = registry.findStudentByEmail("alice@school.edu");
        assertNotNull(found);
        assertEquals("STU001", found.getStudentId());
    }

    @Test
    @DisplayName("Should find student by email ignoring case")
    public void testFindStudentByEmailDifferentCase() {
        registry.addStudent(student1);

        Student found = registry.findStudentByEmail("ALICE@School.EDU");
        assertNotNull(found);
        assertEquals(student1, found);
    }

    @Test
    @DisplayName("Should return null for non-existent email")
    public void testFindStudentByEmailNotFound() {
        registry.addStudent(student1);

        assertNull(registry.findStudentByEmail("nobody@school.edu"));
    }

    @Test
    @DisplayName("Should return null for null or empty email")
    public void testFindStudentByEmailNullOrEmpty() {
        registry.addStudent(student1);

        assertNull(registry.findStudentByEmail(null));
        assertNull(registry.findStudentByEmail(""));
        assertNull(registry.findStudentByEmail("   "));
    }
    @Test
    @DisplayName("GPA range should include both boundaries")
    public void testGpaRangeInclusive() {
        registry.addStudent(student1); // 3.8
        registry.addStudent(student2); // 3.5
        registry.addStudent(student3); // 3.9

        List<Student> result = registry.findStudentsByGpaRange(3.5, 3.8);
        assertEquals(2, result.size());
        assertTrue(result.contains(student1));
        assertTrue(result.contains(student2));
        assertFalse(result.contains(student3));
    }

    @Test
    @DisplayName("GPA range should return empty list when nothing matches")
    public void testGpaRangeNoMatches() {
        registry.addStudent(student1);
        registry.addStudent(student2);

        assertTrue(registry.findStudentsByGpaRange(0.0, 3.0).isEmpty());
    }

    @Test
    @DisplayName("GPA range should return everyone when range covers all")
    public void testGpaRangeAllMatch() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        assertEquals(3, registry.findStudentsByGpaRange(0.0, 4.0).size());
    }

    @Test
    @DisplayName("GPA range with min greater than max should return empty list")
    public void testGpaRangeMinGreaterThanMax() {
        registry.addStudent(student1);

        assertTrue(registry.findStudentsByGpaRange(4.0, 3.0).isEmpty());
    }

    @Test
    @DisplayName("GPA range on empty registry should return empty list")
    public void testGpaRangeEmptyRegistry() {
        assertTrue(registry.findStudentsByGpaRange(0.0, 4.0).isEmpty());
    }

    @Test
    @DisplayName("Should find students by exact email domain")
    public void testEmailDomainExact() {
        registry.addStudent(student1);
        registry.addStudent(student2);

        assertEquals(2, registry.findStudentsByEmailDomain("school.edu").size());
        assertEquals(2, registry.findStudentsByEmailDomain("@school.edu").size());
    }

    @Test
    @DisplayName("Email domain search should ignore case")
    public void testEmailDomainCaseInsensitive() {
        registry.addStudent(student1);

        assertEquals(1, registry.findStudentsByEmailDomain("SCHOOL.EDU").size());
    }

    @Test
    @DisplayName("Email domain search should not match partial domains")
    public void testEmailDomainNoPartialMatch() {
        registry.addStudent(student1);

        assertTrue(registry.findStudentsByEmailDomain("gmail.com").isEmpty());
        assertTrue(registry.findStudentsByEmailDomain("edu").isEmpty());
        assertTrue(registry.findStudentsByEmailDomain("school").isEmpty());
    }

    @Test
    @DisplayName("Email domain search should handle null, blank and empty registry")
    public void testEmailDomainEdgeCases() {
        assertTrue(registry.findStudentsByEmailDomain("school.edu").isEmpty()); // empty registry

        registry.addStudent(student1);
        assertTrue(registry.findStudentsByEmailDomain(null).isEmpty());
        assertTrue(registry.findStudentsByEmailDomain("").isEmpty());
        assertTrue(registry.findStudentsByEmailDomain("   ").isEmpty());
    }

    @Test
    @DisplayName("Should sort with a custom comparator")
    public void testGetAllStudentsSortedWithComparator() {
        registry.addStudent(student1); // Alice 3.8
        registry.addStudent(student2); // Bob 3.5
        registry.addStudent(student3); // Charlie 3.9

        List<Student> byGpa = registry.getAllStudentsSorted(new StudentGpaNameComparator());
        assertEquals(List.of(student3, student1, student2), byGpa);

        List<Student> byNameDesc = registry.getAllStudentsSorted(new StudentNameComparator().reversed());
        assertEquals(List.of(student3, student2, student1), byNameDesc);
    }

    @Test
    @DisplayName("Sorting with a comparator should not change the registry")
    public void testSortedDoesNotModifyRegistry() {
        registry.addStudent(student2);
        registry.addStudent(student1);

        registry.getAllStudentsSorted(new StudentNameComparator());

        assertEquals(2, registry.getStudentCount());
    }

    @Test
    @DisplayName("Sorting an empty registry should return an empty list")
    public void testSortedEmptyRegistry() {
        assertTrue(registry.getAllStudentsSorted(new StudentNameComparator()).isEmpty());
    }

    @Test
    @DisplayName("Sorting with a null comparator should throw")
    public void testSortedNullComparator() {
        assertThrows(IllegalArgumentException.class, () -> registry.getAllStudentsSorted(null));
    }
}