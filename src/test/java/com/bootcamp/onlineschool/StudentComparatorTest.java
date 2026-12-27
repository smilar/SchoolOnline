package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.comparator.StudentEmailDomainComparator;
import com.bootcamp.onlineschool.comparator.StudentGpaNameComparator;
import com.bootcamp.onlineschool.comparator.StudentNameComparator;
import com.bootcamp.onlineschool.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class StudentComparatorTest {
    private StudentRegistry registry;
    private Student alice;
    private Student bob;
    private Student charlie;
    private Student diana;

    @BeforeEach
    void setUp() {
        registry = new StudentRegistry();
        alice = new Student("S01", "alice", "alice@cs.school.edu", 3.5, 20);
        bob = new Student("S02", "Bob", "bob@eng.school.edu", 3.8, 21);
        charlie = new Student("S03", "Charlie", "charlie@cs.school.edu", 3.5, 22);
        diana = new Student("S04", "diana", "diana@school.edu", 4.0, 19);

    }

@Test
@DisplayName("StudentNameComparator sorts case-insensitively")
void testNameComparator() {
        List<Student> students = Arrays.asList(charlie, diana, bob, alice);
        students.sort(new StudentNameComparator());

        assertEquals("alice", students.get(0).getName());
        assertEquals("Bob", students.get(1).getName());
        assertEquals("Charlie", students.get(2).getName());
        assertEquals("diana", students.get(3).getName());
    }

@Test
@DisplayName("StudentGpaNameComparator sorts by GPA desc then Name asc")
void testGpaNameComparatorTieBreaking() {
        List<Student> students = Arrays.asList(charlie, diana, bob, alice);
        students.sort(new StudentGpaNameComparator());

        assertEquals(diana, students.get(0));
        assertEquals(bob, students.get(1));
        assertEquals(alice, students.get(2));
        assertEquals(charlie, students.get(3));
    }

    @Test
    @DisplayName("StudentEmailDomainComparator sorts by domain then Name")
    void testEmailDomainComparatorTieBreaking() {
        List<Student> students = Arrays.asList(diana, charlie, bob, alice);
        students.sort(new StudentEmailDomainComparator());

        // cs.school.edu (alice, Charlie) -> eng.school.edu (Bob) -> school.edu (diana)
        assertEquals(alice, students.get(0));
        assertEquals(charlie, students.get(1));
        assertEquals(bob, students.get(2));
        assertEquals(diana, students.get(3));
    }

  @Test
  @DisplayName("getAllStudentsSorted works with empty and single-element lists")
  void testEmptyAndSingleElement() {
        assertTrue(registry.getAllStudentsSorted(new StudentNameComparator()).isEmpty());

        registry.addStudent(diana);
        List<Student> single = registry.getAllStudentsSorted(new StudentGpaNameComparator());
        assertEquals(1, single.size());
        assertEquals(diana, single.get(0));
    }
  
  @Test
  @DisplayName("Should handle null elements and null comparator safely")
  void testNullHandling() {
        List<Student> withNulls = new ArrayList<>(Arrays.asList(null, bob, alice, null));
        withNulls.sort(new StudentNameComparator());
        assertEquals(alice, withNulls.get(0));
        assertEquals(bob, withNulls.get(1));
        assertNull(withNulls.get(2));
        assertNull(withNulls.get(3));

        StudentNameComparator nameComp = new StudentNameComparator();
        assertEquals(0, nameComp.compare(null, null));
        assertTrue(nameComp.compare(null, alice) > 0);
        assertTrue(nameComp.compare(alice, null) < 0);

        assertThrows(IllegalArgumentException.class, () -> registry.getAllStudentsSorted(null));
    }

  @Test
  @DisplayName("Sorting empty list directly with comparators does not throw")
    void testSortEmptyList() {
        List<Student> empty = new ArrayList<>(Collections.emptyList());
        assertDoesNotThrow(() -> empty.sort(new StudentNameComparator()));
        assertDoesNotThrow(() -> empty.sort(new StudentGpaNameComparator()));
        assertDoesNotThrow(() -> empty.sort(new StudentEmailDomainComparator()));
        assertTrue(empty.isEmpty());
    }

   
}