package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.service.CourseService;

import java.util.List;
import java.util.Scanner;

public class CourseUI {
    private final Scanner sc = new Scanner(System.in);
    private final CourseService courseService;

    //  Constructor Injection
    public CourseUI(CourseService courseService) {
        this.courseService = courseService;
    }

    public void showMenu() {
        while (true) {
            System.out.println("\n--- Course Menu ---");
            System.out.println("1. Add new course");
            System.out.println("2. View all courses");
            System.out.println("3. Activate/Deactivate a course");
            System.out.println("0. Back");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addCourse();
                case 2 -> viewCourses();
                case 3 -> activateOrDeactivateCourse();
                case 0 -> {
                    return; // go back to main menu
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private void addCourse() {
        sc.nextLine(); // clear buffer

        System.out.print("Enter Course Name: ");
        String courseName = sc.nextLine();

        System.out.print("Enter Description: ");
        String description = sc.nextLine();

        System.out.print("Enter Duration In Weeks: ");
        int durationInWeeks = sc.nextInt();

        courseService.addCourse(courseName, description, durationInWeeks);
        System.out.println("Course added successfully");
    }

    private void viewCourses() {
        List<Course> courses = courseService.getAllCourses();

        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        System.out.println("\n--- Course List ---");
        for (Course course : courses) {
            System.out.println(course);
        }
    }

    private void activateOrDeactivateCourse() {
        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();

        boolean success = courseService.activateOrDeactivateCourse(id);

        if (success) {
            System.out.println("Course status changed successfully.");
        } else {
            System.out.println("Course not found.");
        }
    }
}
