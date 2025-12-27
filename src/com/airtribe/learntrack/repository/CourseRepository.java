package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Student;

import java.util.*;

public class CourseRepository {

    private final Map<Integer, Course> store = new HashMap<>();

    public Course save(Course course) {
        store.put(course.getId(), course);
        return course;
    }

    public Course findById(int id) {
        return store.get(id);
    }

    public List<Course> findAll() {
        return new ArrayList<>(store.values());
    }
}
