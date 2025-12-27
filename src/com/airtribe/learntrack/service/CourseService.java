package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGeneratorUtil;

import java.util.List;

public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) { this.courseRepository = courseRepository;}

    //    Add Course
    public Course addCourse(String courseName, String description, int durationInWeeks){

        int id = IdGeneratorUtil.getNextCourseId();

        Course course = new Course(id, courseName, description, durationInWeeks, true);

        return courseRepository.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public boolean activateOrDeactivateCourse(int id) {
        Course course = courseRepository.findById(id);

        if (course == null) {
            return false;
        }

        course.setActive(!course.isActive());

        courseRepository.save(course);
        return true;
    }

}
