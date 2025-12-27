package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.InvalidStudentDataException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGeneratorUtil;

import java.util.List;

public class PersonService {

    private final StudentRepository studentRepository;

    public PersonService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Add Student
    public Student addStudent(String firstName, String lastName, String email, String batch) {
        validateStudent(email);

        int id = IdGeneratorUtil.getNextStudentId();

        Student student = new Student(id, firstName, lastName, email, batch, true);

        return studentRepository.save(student);
    }

    // View All Students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    //  Search Student by ID
    public Student getStudentById(int id) {
        return studentRepository.findById(id);
    }

    //  Deactivate Student
    public boolean deactivateStudent(int id) {
        Student student = studentRepository.findById(id);

        if (student == null) {
            return false;
        }

        student.setActive(false);
        studentRepository.save(student);
        return true;
    }

    //  Validation extracted
    private void validateStudent(String email) {
        if (email == null || !email.contains("@")) {
            throw new InvalidStudentDataException("Invalid email address");
        }
    }
}