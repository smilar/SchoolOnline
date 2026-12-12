package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import com.bootcamp.onlineschool.comparator.StudentGpaNameComparator;
import com.bootcamp.onlineschool.comparator.StudentNameComparator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;
import java.util.Map;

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

    private Student gpaStudent(String id, String name, double gpa) {
        return new Student(id, name, id.toLowerCase() + "@school.edu", gpa, 20);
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

    // ---------- getGpaDistribution ----------

    @Test
    @DisplayName("Distribution should place boundary GPAs in the right band")
    public void testDistributionBoundaries() {
        registry.addStudent(gpaStudent("D01", "A1", 4.0));
        registry.addStudent(gpaStudent("D02", "A2", 3.7));
        registry.addStudent(gpaStudent("D03", "B1", 3.69));
        registry.addStudent(gpaStudent("D04", "B2", 2.7));
        registry.addStudent(gpaStudent("D05", "C1", 2.69));
        registry.addStudent(gpaStudent("D06", "C2", 1.7));
        registry.addStudent(gpaStudent("D07", "D1", 1.69));
        registry.addStudent(gpaStudent("D08", "D2", 1.0));
        registry.addStudent(gpaStudent("D09", "F1", 0.99));
        registry.addStudent(gpaStudent("D10", "F2", 0.0));

        Map<String, Integer> dist = registry.getGpaDistribution();

        assertEquals(2, dist.get("A"));
        assertEquals(2, dist.get("B"));
        assertEquals(2, dist.get("C"));
        assertEquals(2, dist.get("D"));
        assertEquals(2, dist.get("F"));
    }

    @Test
    @DisplayName("Distribution should show zeros for empty bands and empty registry")
    public void testDistributionEmptyBands() {
        Map<String, Integer> empty = registry.getGpaDistribution();
        assertEquals(List.of("A", "B", "C", "D", "F"), List.copyOf(empty.keySet()));
        assertTrue(empty.values().stream().allMatch(c -> c == 0));

        registry.addStudent(student1); // 3.8
        registry.addStudent(student3); // 3.9
        Map<String, Integer> dist = registry.getGpaDistribution();
        assertEquals(2, dist.get("A"));
        assertEquals(0, dist.get("F"));
    }

    @Test
    @DisplayName("Distribution should work with a single student")
    public void testDistributionSingleStudent() {
        registry.addStudent(student2); // 3.5
        Map<String, Integer> dist = registry.getGpaDistribution();

        assertEquals(1, dist.get("B"));
        assertEquals(1, dist.values().stream().mapToInt(Integer::intValue).sum());
    }

    // ---------- getTopStudents ----------

    @Test
    @DisplayName("Top N should return the highest GPAs first")
    public void testTopStudents() {
        registry.addStudent(student1); // 3.8
        registry.addStudent(student2); // 3.5
        registry.addStudent(student3); // 3.9

        assertEquals(List.of(student3, student1), registry.getTopStudents(2));
    }

    @Test
    @DisplayName("Top N should break ties by name")
    public void testTopStudentsTies() {
        Student zed = gpaStudent("T01", "Zed", 3.5);
        Student amy = gpaStudent("T02", "Amy", 3.5);
        Student bob = gpaStudent("T03", "Bob", 3.9);
        registry.addStudent(zed);
        registry.addStudent(amy);
        registry.addStudent(bob);

        assertEquals(List.of(bob, amy), registry.getTopStudents(2));
    }

    @Test
    @DisplayName("Top N should handle n = 0, n larger than the registry, and empty registry")
    public void testTopStudentsEdgeCases() {
        assertTrue(registry.getTopStudents(5).isEmpty());

        registry.addStudent(student1);
        registry.addStudent(student2);

        assertTrue(registry.getTopStudents(0).isEmpty());
        assertEquals(2, registry.getTopStudents(10).size());
    }

    @Test
    @DisplayName("Top N should reject a negative n")
    public void testTopStudentsNegative() {
        assertThrows(IllegalArgumentException.class, () -> registry.getTopStudents(-1));
    }

    // ---------- getStudentsByGpaPercentile ----------

    private void addFourStudents() {
        registry.addStudent(gpaStudent("P01", "Low", 2.0));   // 0th percentile
        registry.addStudent(gpaStudent("P02", "Mid", 3.0));   // 25th
        registry.addStudent(gpaStudent("P03", "High", 3.5));  // 50th
        registry.addStudent(gpaStudent("P04", "Top", 4.0));   // 75th
    }

    @Test
    @DisplayName("0th percentile should return everyone")
    public void testPercentileZero() {
        addFourStudents();
        assertEquals(4, registry.getStudentsByGpaPercentile(0).size());
    }

    @Test
    @DisplayName("50th percentile should return the upper half")
    public void testPercentileFifty() {
        addFourStudents();
        List<Student> result = registry.getStudentsByGpaPercentile(50);

        assertEquals(2, result.size());
        assertEquals(
                List.of("High", "Top"),
                result.stream().map(Student::getName).sorted().collect(java.util.stream.Collectors.toList()));
    }

    @Test
    @DisplayName("100th percentile should return nobody")
    public void testPercentileHundred() {
        addFourStudents();
        assertTrue(registry.getStudentsByGpaPercentile(100).isEmpty());
    }

    @Test
    @DisplayName("Percentile should handle ties, a single student and an empty registry")
    public void testPercentileEdgeCases() {
        assertTrue(registry.getStudentsByGpaPercentile(50).isEmpty());

        registry.addStudent(gpaStudent("E01", "One", 3.0));
        assertEquals(1, registry.getStudentsByGpaPercentile(0).size());
        assertTrue(registry.getStudentsByGpaPercentile(1).isEmpty());

        // tied students share the same percentile
        registry.clear();
        registry.addStudent(gpaStudent("E02", "TieA", 3.0));
        registry.addStudent(gpaStudent("E03", "TieB", 3.0));
        registry.addStudent(gpaStudent("E04", "Best", 4.0));
        assertEquals(3, registry.getStudentsByGpaPercentile(0).size());
        assertEquals(1, registry.getStudentsByGpaPercentile(50).size());
    }

    @Test
    @DisplayName("Percentile outside 0 to 100 should throw")
    public void testPercentileInvalid() {
        assertThrows(IllegalArgumentException.class, () -> registry.getStudentsByGpaPercentile(-1));
        assertThrows(IllegalArgumentException.class, () -> registry.getStudentsByGpaPercentile(100.1));
    }
}