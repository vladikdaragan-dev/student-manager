package com.university.student_manager;

import com.university.student_manager.controller.StudentController;
import com.university.student_manager.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.university.student_manager.model.Student;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class StudentManagerApplicationTests {

    private final StudentService studentService =new StudentService();
    private final StudentController studentController = new StudentController(studentService);

	@Test
	void contextLoads() {
	}

    @Test
    void createStudentShouldSetIdAndSaveStudent() {
        Student student = new Student(null, "Ivan", "Petrov", "ivan@example.com", 20);

        Student createdStudent = studentController.createStudent(student);

        assertEquals(1L, createdStudent.getId());
        assertEquals("Ivan", createdStudent.getFirstName());
        assertEquals("Petrov", createdStudent.getLastName());
        assertEquals("ivan@example.com", createdStudent.getEmail());
        assertEquals(20, createdStudent.getAge());
    }

    @Test
    void getAllStudentsShouldReturnStudents() {
        Student firstStudent = new Student(null, "Ivan", "Petrov", "ivan@example.com", 20);
        Student secondStudent = new Student(null, "Anna", "Ivanova", "anna@example.com", 22);

        studentController.createStudent(firstStudent);
        studentController.createStudent(secondStudent);

        List<Student> students = studentController.getAllStudents();

        assertEquals(2, students.size());
    }
}
