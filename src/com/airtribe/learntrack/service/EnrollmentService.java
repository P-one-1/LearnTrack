package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.InvalidEnrollmentException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGeneratorUtil;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.repository.CourseRepository;

import java.util.List;

public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository, StudentRepository studentRepository, CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public Enrollment createEnrollment(int studentId, int courseId, String enrollmentDate) {
        validateStudent(studentId);
        validateCourse(courseId);

        int id = IdGeneratorUtil.getNextEnrollmentId();

        Enrollment enrollment = new Enrollment(id, studentId, courseId, enrollmentDate);
        return enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getAllEnrollments(int studentId) {
        return  enrollmentRepository.findByStudentId(studentId);
    }

    public void completeEnrollment(int enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId);

        if (enrollment.getStatus() != Enrollment.EnrollmentStatus.ACTIVE) {
            throw new InvalidEnrollmentException(
                    "Only ACTIVE enrollments can be completed"
            );
        }

        enrollment.setStatus(Enrollment.EnrollmentStatus.COMPLETED);
    }

    public void cancelEnrollment(int enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId);

        if (enrollment.getStatus() == Enrollment.EnrollmentStatus.COMPLETED) {
            throw new InvalidEnrollmentException(
                    "Completed enrollment cannot be cancelled"
            );
        }

        enrollment.setStatus(Enrollment.EnrollmentStatus.CANCELLED);
    }

    //  validate student
    private void validateStudent(int studentId) {
        var student = studentRepository.findById(studentId);
        if (!student.isActive()) {
            throw new InvalidEnrollmentException("Student is inactive");
        }
    }

    //  validate course
    private void validateCourse(int courseId) {
        var course = courseRepository.findById(courseId);
        if (!course.isActive()) {
            throw new InvalidEnrollmentException("Course is inactive");
        }
    }
}