package com.university.student_manager.service;

import com.university.student_manager.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();
    Long nextId = 1L;

    public List<Student> getAllStudents(){
        return new ArrayList<>(students);
    }
    public Optional<Student> getStudentById(Long id){
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst();
    }

    public Student createStudent(Student student){
        student.setId(nextId++);
        students.add(student);
        return student;
    }

    public Optional<Student> updateStudent(Long id, Student updateStudent){
        return getStudentById(id)
                .map(student -> {
                    student.setFirstName(updateStudent.getFirstName());
                    student.setLastName(updateStudent.getLastName());
                    student.setEmail(updateStudent.getEmail());
                    student.setAge(updateStudent.getAge());
                    return student;
                });
    }

    public boolean deleteStudent(Long id){
        return students.removeIf(student -> student.getId().equals(id));
    }
}
