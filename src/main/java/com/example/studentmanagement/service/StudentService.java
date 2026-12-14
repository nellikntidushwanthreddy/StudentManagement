package com.example.studentmanagement.service;



import java.util.List;

import org.springframework.stereotype.Service;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Add student
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get student by ID
    public Student getStudentById(int id) {
        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found"));
    }

    // Update student
    public Student updateStudent(int id, Student newStudent) {

        Student existingStudent = getStudentById(id);

        existingStudent.setName(newStudent.getName());
        existingStudent.setEmail(newStudent.getEmail());
        existingStudent.setAge(newStudent.getAge());

        return studentRepository.save(existingStudent);
    }

    // Delete student
    public void deleteStudent(int id) {

        Student student = getStudentById(id);

        studentRepository.delete(student);
    }
}
