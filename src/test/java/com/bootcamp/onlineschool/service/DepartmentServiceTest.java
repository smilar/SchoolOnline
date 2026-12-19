package com.bootcamp.onlineschool.service;

import com.bootcamp.onlineschool.model.Department;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@DisplayName("DepartmentService Tests")
public class DepartmentServiceTest {

    @Autowired
    private DepartmentService departmentService;

    @BeforeEach
    void setUp() {
        departmentService.clear();
    }

    @Test
    @DisplayName("Should create department successfully")
    void testCreateDepartment() {
        Department dept = departmentService.createDepartment("DEPT01", "Computer Science", "Dr. Sarah", 250000.0);

        assertAll("Verify created department",
                () -> assertNotNull(dept),
                () -> assertEquals("DEPT01", dept.getId()),
                () -> assertEquals("Computer Science", dept.getName()),
                () -> assertEquals("Dr. Sarah", dept.getHead()),
                () -> assertEquals(250000.0, dept.getBudget(), 0.001),
                () -> assertEquals(0, dept.getTeacherCount())
        );
    }

    @Test
    @DisplayName("Should throw DepartmentAlreadyExistsException on duplicate ID")
    void testCreateDuplicateDepartment() {
        departmentService.createDepartment("DEPT01", "Computer Science", "Dr. Sarah", 250000.0);

        assertThrows(DepartmentService.DepartmentAlreadyExistsException.class,
                () -> departmentService.createDepartment("DEPT01", "Duplicate CS", "Dr. Other", 100000.0));
    }

    @Test
    @DisplayName("Should find department by ID")
    void testGetDepartmentById() {
        departmentService.createDepartment("DEPT02", "Mathematics", "Prof. Alan", 180000.0);

        Department found = departmentService.getDepartmentById("DEPT02");

        assertEquals("Mathematics", found.getName());
        assertEquals("Prof. Alan", found.getHead());
    }

    @Test
    @DisplayName("Should throw DepartmentNotFoundException when department does not exist")
    void testGetNonExistentDepartment() {
        assertThrows(DepartmentService.DepartmentNotFoundException.class,
                () -> departmentService.getDepartmentById("DEPT999"));
    }

    @Test
    @DisplayName("Should return all departments")
    void testGetAllDepartments() {
        departmentService.createDepartment("DEPT01", "CS", "Dr. Sarah", 250000.0);
        departmentService.createDepartment("DEPT02", "Math", "Prof. Alan", 150000.0);
        departmentService.createDepartment("DEPT03", "Physics", "Dr. Marie", 200000.0);

        List<Department> departments = departmentService.getAllDepartments();

        assertEquals(3, departments.size());
    }

    @Test
    @DisplayName("Should assign teachers to department and prevent duplicates")
    void testAssignTeacherToDepartment() {
        departmentService.createDepartment("DEPT01", "CS", "Dr. Sarah", 250000.0);

        boolean first = departmentService.assignTeacherToDepartment("DEPT01", "T001");
        boolean duplicate = departmentService.assignTeacherToDepartment("DEPT01", "T001");
        boolean second = departmentService.assignTeacherToDepartment("DEPT01", "T002");

        Department dept = departmentService.getDepartmentById("DEPT01");
        assertAll("Verify teacher assignments",
                () -> assertTrue(first),
                () -> assertFalse(duplicate),
                () -> assertTrue(second),
                () -> assertEquals(2, dept.getTeacherCount()),
                () -> assertTrue(dept.getTeacherIds().contains("T001")),
                () -> assertTrue(dept.getTeacherIds().contains("T002"))
        );
    }

    @Test
    @DisplayName("Should remove teacher from department")
    void testRemoveTeacherFromDepartment() {
        departmentService.createDepartment("DEPT01", "CS", "Dr. Sarah", 250000.0);
        departmentService.assignTeacherToDepartment("DEPT01", "T001");
        departmentService.assignTeacherToDepartment("DEPT01", "T002");

        boolean removed = departmentService.removeTeacherFromDepartment("DEPT01", "T001");
        boolean removedAgain = departmentService.removeTeacherFromDepartment("DEPT01", "T001");

        Department dept = departmentService.getDepartmentById("DEPT01");
        assertTrue(removed);
        assertFalse(removedAgain);
        assertEquals(1, dept.getTeacherCount());
        assertFalse(dept.getTeacherIds().contains("T001"));
    }

    @Test
    @DisplayName("Should throw DepartmentNotFoundException when assigning or removing teacher on missing department")
    void testTeacherOperationsOnMissingDepartment() {
        assertAll("Verify missing department exceptions",
                () -> assertThrows(DepartmentService.DepartmentNotFoundException.class,
                        () -> departmentService.assignTeacherToDepartment("MISSING", "T001")),
                () -> assertThrows(DepartmentService.DepartmentNotFoundException.class,
                        () -> departmentService.removeTeacherFromDepartment("MISSING", "T001"))
        );
    }

    @Test
    @DisplayName("Should calculate total budget across all departments")
    void testGetTotalBudget() {
        departmentService.createDepartment("DEPT01", "CS", "Dr. Sarah", 250000.0);
        departmentService.createDepartment("DEPT02", "Math", "Prof. Alan", 150000.0);
        departmentService.createDepartment("DEPT03", "Physics", "Dr. Marie", 125500.50);

        assertEquals(525500.50, departmentService.getTotalBudget(), 0.001);
    }

    @Test
    @DisplayName("Should return zero total budget when no departments exist")
    void testGetTotalBudgetWhenEmpty() {
        assertEquals(0.0, departmentService.getTotalBudget(), 0.001);
        assertTrue(departmentService.getAllDepartments().isEmpty());
    }

    @Test
    @DisplayName("Should filter departments by inclusive budget range")
    void testGetDepartmentsByBudgetRange() {
        departmentService.createDepartment("DEPT01", "Arts", "Dr. A", 80000.0);
        departmentService.createDepartment("DEPT02", "Math", "Dr. B", 150000.0);
        departmentService.createDepartment("DEPT03", "CS", "Dr. C", 250000.0);
        departmentService.createDepartment("DEPT04", "Medicine", "Dr. D", 400000.0);

        List<Department> midRange = departmentService.getDepartmentsByBudgetRange(150000.0, 250000.0);

        assertEquals(2, midRange.size());
        assertTrue(midRange.stream().allMatch(d -> d.getBudget() >= 150000.0 && d.getBudget() <= 250000.0));
    }

    @Test
    @DisplayName("Should throw exception for invalid budget range")
    void testInvalidBudgetRange() {
        assertAll("Verify invalid range validation",
                () -> assertThrows(IllegalArgumentException.class,
                        () -> departmentService.getDepartmentsByBudgetRange(300000.0, 100000.0)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> departmentService.getDepartmentsByBudgetRange(-10.0, 100000.0))
        );
    }

    @Test
    @DisplayName("Should verify department isWithinBudget logic")
    void testIsWithinBudget() {
        Department dept = departmentService.createDepartment("DEPT01", "CS", "Dr. Sarah", 100000.0);

        assertAll("Verify budget boundaries",
                () -> assertTrue(dept.isWithinBudget(0.0)),
                () -> assertTrue(dept.isWithinBudget(50000.0)),
                () -> assertTrue(dept.isWithinBudget(100000.0)),
                () -> assertFalse(dept.isWithinBudget(100000.01)),
                () -> assertFalse(dept.isWithinBudget(-1.0))
        );
    }

    @Test
    @DisplayName("Should delete department and validate negative budget edge case")
    void testDeleteDepartmentAndEdgeCases() {
        departmentService.createDepartment("DEPT01", "CS", "Dr. Sarah", 200000.0);

        assertTrue(departmentService.deleteDepartment("DEPT01"));
        assertFalse(departmentService.deleteDepartment("DEPT01"));
        assertEquals(0, departmentService.getTotalDepartments());
        assertThrows(IllegalArgumentException.class,
                () -> departmentService.createDepartment("DEPT02", "Bad", "Head", -500.0));
    }
}