package com.bootcamp.onlineschool.integration;

import com.bootcamp.onlineschool.StudentRegistry;
import com.bootcamp.onlineschool.TeacherRegistry;
import com.bootcamp.onlineschool.model.Course;
import com.bootcamp.onlineschool.model.Department;
import com.bootcamp.onlineschool.model.Student;
import com.bootcamp.onlineschool.model.Teacher;
import com.bootcamp.onlineschool.service.CourseService;
import com.bootcamp.onlineschool.service.DepartmentService;
import com.bootcamp.onlineschool.service.StudentService;
import com.bootcamp.onlineschool.service.TeacherService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@DisplayName("Multi-Service Integration Test Suite")
public class ServiceIntegrationTest {

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRegistry studentRegistry;

    @Autowired
    private CourseService courseService;

    @Autowired
    private TeacherService teacherService;

    @Autowired
    private TeacherRegistry teacherRegistry;

    @Autowired
    private DepartmentService departmentService;

    @BeforeEach
    void setUp() {
        studentRegistry.clear();
        teacherRegistry.clear();
        departmentService.clear();
        courseService.getAllCourses().forEach(c -> courseService.deleteCourse(c.getCourseId()));

        departmentService.createDepartment("DEPT_CS", "Computer Science", "Dr. Sarah Ahmed", 300000.0);
        departmentService.createDepartment("DEPT_MATH", "Mathematics", "Prof. Alan Turing", 200000.0);

        teacherService.addTeacher(new Teacher("T001", "Dr. Sarah Ahmed", "sarah@school.edu", "Computer Science", 10));
        teacherService.addTeacher(new Teacher("T002", "Dr. Omar Khalid", "omar@school.edu", "Computer Science", 6));
        teacherService.addTeacher(new Teacher("T003", "Prof. Alan Turing", "alan@school.edu", "Mathematics", 15));

        departmentService.assignTeacherToDepartment("DEPT_CS", "T001");
        departmentService.assignTeacherToDepartment("DEPT_CS", "T002");
        departmentService.assignTeacherToDepartment("DEPT_MATH", "T003");

        courseService.createCourse("CS101", "Intro to Java", 3, "Dr. Sarah Ahmed", 2);
        courseService.createCourse("CS202", "Spring Boot Fundamentals", 4, "Dr. Omar Khalid", 3);
        courseService.createCourse("MATH101", "Discrete Mathematics", 3, "Prof. Alan Turing", 2);

        studentService.addStudent(new Student("S001", "Alice Johnson", "alice@school.edu", 3.9));
        studentService.addStudent(new Student("S002", "Bob Smith", "bob@school.edu", 3.4));
        studentService.addStudent(new Student("S003", "Charlie Brown", "charlie@school.edu", 3.8));
    }

    @Test
    @DisplayName("1. Should execute complete academic workflow: Department -> Teachers -> Courses -> Students")
    void testCompleteAcademicWorkflow() {
        Department phyDept = departmentService.createDepartment("DEPT_PHY", "Physics", "Dr. Marie Curie", 250000.0);
        Teacher phyTeacher = new Teacher("T004", "Dr. Marie Curie", "marie@school.edu", "Physics", 14);
        teacherService.addTeacher(phyTeacher);
        assertTrue(departmentService.assignTeacherToDepartment(phyDept.getId(), phyTeacher.getId()));

        Course phyCourse = courseService.createCourse("PHY101", "Quantum Mechanics", 4, phyTeacher.getName(), 2);
        Student newStudent = new Student("S004", "Diana Prince", "diana@school.edu", 4.0);
        studentService.addStudent(newStudent);
        assertTrue(courseService.enrollStudent(phyCourse.getCourseId()));

        assertAll("Verify full workflow consistency",
                () -> assertEquals(3, departmentService.getTotalDepartments()),
                () -> assertEquals(1, departmentService.getDepartmentById("DEPT_PHY").getTeacherCount()),
                () -> assertEquals(4, teacherService.getTotalTeachers()),
                () -> assertEquals(4, courseService.getTotalCourses()),
                () -> assertEquals(1, courseService.getCourseById("PHY101").getEnrolledStudents()),
                () -> assertEquals(4, studentService.getTotalStudents())
        );
    }

    @Test
    @DisplayName("2. Should query all teachers belonging to a department across DepartmentService and TeacherService")
    void testFindAllTeachersInDepartment() {
        Department csDept = departmentService.getDepartmentById("DEPT_CS");

        List<Teacher> resolvedFromIds = csDept.getTeacherIds().stream()
                .map(teacherService::findTeacherById)
                .toList();
        List<Teacher> queriedByDeptName = teacherService.findTeachersByDepartment(csDept.getName());

        assertAll("Verify cross-service teacher resolution",
                () -> assertEquals(2, resolvedFromIds.size()),
                () -> assertEquals(2, queriedByDeptName.size()),
                () -> assertTrue(resolvedFromIds.containsAll(queriedByDeptName))
        );
    }

    @Test
    @DisplayName("3. Should query all courses taught by a specific teacher across TeacherService and CourseService")
    void testFindAllCoursesTaughtByTeacher() {
        Teacher sarah = teacherService.findTeacherById("T001");
        courseService.createCourse("CS305", "Microservices Architecture", 4, sarah.getName(), 25);

        List<Course> sarahCourses = courseService.getAllCourses().stream()
                .filter(c -> c.getInstructor().equals(sarah.getName()))
                .toList();

        assertEquals(2, sarahCourses.size());
        assertTrue(sarahCourses.stream().anyMatch(c -> c.getCourseId().equals("CS101")));
        assertTrue(sarahCourses.stream().anyMatch(c -> c.getCourseId().equals("CS305")));
    }

    @Test
    @DisplayName("4. Should track student enrollments across all courses belonging to a department")
    void testFindStudentsInDepartmentCourses() {
        Map<String, List<String>> courseRoster = new HashMap<>();

        assertTrue(courseService.enrollStudent("CS101"));
        assertTrue(courseService.enrollStudent("CS101"));
        courseRoster.put("CS101", List.of("S001", "S002"));

        assertTrue(courseService.enrollStudent("CS202"));
        courseRoster.put("CS202", List.of("S003"));

        Department csDept = departmentService.getDepartmentById("DEPT_CS");
        Set<String> csTeacherNames = new HashSet<>();
        for (String tId : csDept.getTeacherIds()) {
            csTeacherNames.add(teacherService.findTeacherById(tId).getName());
        }

        List<Course> csCourses = courseService.getAllCourses().stream()
                .filter(c -> csTeacherNames.contains(c.getInstructor()))
                .toList();

        int totalEnrolledSeats = csCourses.stream().mapToInt(Course::getEnrolledStudents).sum();
        List<Student> csStudents = csCourses.stream()
                .flatMap(c -> courseRoster.getOrDefault(c.getCourseId(), List.of()).stream())
                .distinct()
                .map(studentService::findStudentById)
                .toList();

        assertAll("Verify department courses and enrolled students",
                () -> assertEquals(2, csCourses.size()),
                () -> assertEquals(3, totalEnrolledSeats),
                () -> assertEquals(3, csStudents.size()),
                () -> assertTrue(courseService.getCourseById("CS101").isFull())
        );
    }

    @Test
    @DisplayName("5. Should cascade teacher removal by updating department roster and reassigning courses")
    void testCascadingTeacherRemoval() {
        Teacher departingTeacher = teacherService.findTeacherById("T002");
        Teacher replacementTeacher = teacherService.findTeacherById("T001");

        assertTrue(departmentService.removeTeacherFromDepartment("DEPT_CS", departingTeacher.getId()));
        courseService.getAllCourses().stream()
                .filter(c -> c.getInstructor().equals(departingTeacher.getName()))
                .forEach(c -> courseService.updateInstructor(c.getCourseId(), replacementTeacher.getName()));
        assertTrue(teacherService.removeTeacher(departingTeacher.getId()));

        assertAll("Verify cascading teacher removal results",
                () -> assertEquals(1, departmentService.getDepartmentById("DEPT_CS").getTeacherCount()),
                () -> assertEquals("Dr. Sarah Ahmed", courseService.getCourseById("CS202").getInstructor()),
                () -> assertEquals(2, teacherService.getTotalTeachers()),
                () -> assertThrows(TeacherService.TeacherNotFoundException.class,
                        () -> teacherService.findTeacherById("T002"))
        );
    }

    @Test
    @DisplayName("6. Should cascade department removal by reassigning its teachers to General department")
    void testCascadingDepartmentRemoval() {
        Department mathDept = departmentService.getDepartmentById("DEPT_MATH");
        List<String> affectedTeacherIds = List.copyOf(mathDept.getTeacherIds());

        assertTrue(departmentService.deleteDepartment("DEPT_MATH"));
        for (String teacherId : affectedTeacherIds) {
            Teacher teacher = teacherService.findTeacherById(teacherId);
            teacher.setDepartment("General");
        }

        assertAll("Verify cascading department removal results",
                () -> assertEquals(1, departmentService.getTotalDepartments()),
                () -> assertThrows(DepartmentService.DepartmentNotFoundException.class,
                        () -> departmentService.getDepartmentById("DEPT_MATH")),
                () -> assertEquals("General", teacherService.findTeacherById("T003").getDepartment()),
                () -> assertEquals(1, teacherService.findTeachersByDepartment("General").size())
        );
    }

    @Test
    @DisplayName("7. Should maintain state consistency when validation errors occur across services")
    void testDataValidationAcrossServices() {
        int initialStudents = studentService.getTotalStudents();
        int initialTeachers = teacherService.getTotalTeachers();
        int initialCourses = courseService.getTotalCourses();
        int initialDepts = departmentService.getTotalDepartments();

        assertAll("Verify validation rejections across all services",
                () -> assertThrows(IllegalArgumentException.class, () -> studentService.addStudent(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> teacherService.addTeacher(null)),
                () -> assertThrows(CourseService.CourseAlreadyExistsException.class,
                        () -> courseService.createCourse("CS101", "Dup", 3, "Dr. Sarah Ahmed", 10)),
                () -> assertThrows(DepartmentService.DepartmentAlreadyExistsException.class,
                        () -> departmentService.createDepartment("DEPT_CS", "Dup", "Head", 1000.0))
        );

        assertAll("Verify unchanged counts after failed operations",
                () -> assertEquals(initialStudents, studentService.getTotalStudents()),
                () -> assertEquals(initialTeachers, teacherService.getTotalTeachers()),
                () -> assertEquals(initialCourses, courseService.getTotalCourses()),
                () -> assertEquals(initialDepts, departmentService.getTotalDepartments())
        );
    }

    @Test
    @DisplayName("8. Should throw domain-specific exceptions for missing entities in multi-service operations")
    void testMultiServiceExceptionHandling() {
        assertAll("Verify custom domain exceptions",
                () -> assertThrows(StudentService.StudentNotFoundException.class,
                        () -> studentService.findStudentById("S999")),
                () -> assertThrows(TeacherService.TeacherNotFoundException.class,
                        () -> teacherService.findTeacherById("T999")),
                () -> assertThrows(CourseService.CourseNotFoundException.class,
                        () -> courseService.enrollStudent("NO_COURSE")),
                () -> assertThrows(DepartmentService.DepartmentNotFoundException.class,
                        () -> departmentService.assignTeacherToDepartment("NO_DEPT", "T001"))
        );
    }

    @Test
    @DisplayName("9. Should preserve global counts, GPA statistics, and course availability after complex operations")
    void testDataConsistencyAfterComplexOperations() {
        assertTrue(courseService.enrollStudent("CS101"));
        assertTrue(courseService.enrollStudent("CS101"));
        assertFalse(courseService.enrollStudent("CS101"));
        assertTrue(courseService.enrollStudent("CS202"));

        assertTrue(studentService.removeStudent("S002"));
        studentService.addStudent(new Student("S005", "Eva Green", "eva@school.edu", 3.95));

        List<Course> availableCourses = courseService.getAvailableCourses();
        List<Student> highAchievers = studentService.getHighAchievers(3.8);

        assertAll("Verify final cross-service metrics and relationships",
                () -> assertEquals(2, availableCourses.size()),
                () -> assertFalse(availableCourses.stream().anyMatch(c -> c.getCourseId().equals("CS101"))),
                () -> assertEquals(3, studentService.getTotalStudents()),
                () -> assertEquals(3, highAchievers.size()),
                () -> assertEquals((3.9 + 3.8 + 3.95) / 3.0, studentService.getAverageGpa(), 0.01),
                () -> assertEquals(500000.0, departmentService.getTotalBudget(), 0.001),
                () -> assertEquals(3, teacherService.getExperiencedTeachers(5).size())
        );
    }
}