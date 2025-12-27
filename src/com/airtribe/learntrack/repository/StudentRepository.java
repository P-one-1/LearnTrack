package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Student;
import java.util.*;

public class StudentRepository {

    private final Map<Integer, Student> store = new HashMap<>();

    public Student save(Student student) {
        store.put(student.getId(), student);
        return student;
    }

    public Student findById(int id) {
        return store.get(id);
    }

    public List<Student> findAll() {
        return new ArrayList<>(store.values());
    }
}