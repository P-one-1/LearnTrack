package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import java.util.*;

public class EnrollmentRepository {

    private final Map<Integer, Enrollment> store = new HashMap<>();

    public Enrollment save(Enrollment enrollment) {
        store.put(enrollment.getId(), enrollment);
        return enrollment;
    }

    public Enrollment findById(int id) {
        return store.get(id);
    }

    public List<Enrollment> findAll() {
        return new ArrayList<>(store.values());
    }

    public List<Enrollment> findByStudentId(int studentId) {
        List<Enrollment> result = new ArrayList<>();

        for (Enrollment e : store.values()) {
            if (e.getStudentId() == studentId) {
                result.add(e);
            }
        }
        return result;
    }
}