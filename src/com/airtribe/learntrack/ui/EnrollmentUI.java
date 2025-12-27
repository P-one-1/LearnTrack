package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.service.EnrollmentService;

import java.util.List;
import java.util.Scanner;

public class EnrollmentUI {
    private final Scanner sc = new Scanner(System.in);
    private final EnrollmentService enrollmentService;

    public EnrollmentUI(EnrollmentService enrollmentService) {this.enrollmentService = enrollmentService;}

    public void showMenu() {
        while (true) {
            System.out.println("\n--- Enrollment Menu ---");
            System.out.println("1. Enroll a student in a course");
            System.out.println("2. View enrollments for a student");
            System.out.println("3. Mark enrollment as completed");
            System.out.println("4. Mark enrollment as cancelled");
            System.out.println("0. Back");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addEnrollment();
                case 2 -> viewEnrollments();
                case 3 -> markCompleted();
                case 4 -> markCancelled();
                case 0 -> {
                    return; // go back to main menu
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private void addEnrollment() {
        try {
            System.out.print("Enter Student ID: ");
            int studentId = sc.nextInt();

            System.out.print("Enter Course ID: ");
            int courseId = sc.nextInt();

            System.out.print("Enter Enrollment Date: ");
            String enrollmentDate = sc.nextLine();

            enrollmentService.createEnrollment(studentId, courseId, enrollmentDate);
            System.out.println("Enrollment created successfully");

        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewEnrollments() {
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();

        List<Enrollment> enrollments = enrollmentService.getAllEnrollments(studentId);

        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }

        System.out.println("\n--- Course List ---");
        for (Enrollment enrollment : enrollments) {
            System.out.println(enrollment);
        }
    }

    private void markCompleted() {
        System.out.print("Enter Enrollment ID: ");
        int enrollmentId = sc.nextInt();

        enrollmentService.completeEnrollment(enrollmentId);
    }

    private void markCancelled() {
        System.out.print("Enter Enrollment ID: ");
        int enrollmentId = sc.nextInt();

        enrollmentService.cancelEnrollment(enrollmentId);
    }
}
