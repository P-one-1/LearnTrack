package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.service.PersonService;

import java.util.List;
import java.util.Scanner;

public class StudentUI {

    private final Scanner sc = new Scanner(System.in);
    private final PersonService personService;

    //  Constructor Injection
    public StudentUI(PersonService personService) {
        this.personService = personService;
    }

    public void showMenu() {
        while (true) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. Add new student");
            System.out.println("2. View all students");
            System.out.println("3. Search student by ID");
            System.out.println("4. Deactivate a student");
            System.out.println("0. Back");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> searchStudent();
                case 4 -> deactivateStudent();
                case 0 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private void addStudent() {
        sc.nextLine(); // clear buffer

        System.out.print("Enter First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Batch: ");
        String batch = sc.nextLine();

        personService.addStudent(firstName, lastName, email, batch);
        System.out.println("Student added successfully");
    }

    private void viewStudents() {
        List<Student> students = personService.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n--- Student List ---");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private void searchStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student student = personService.getStudentById(id);

        if (student == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println(student);
        }
    }

    private void deactivateStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        boolean success = personService.deactivateStudent(id);

        if (success) {
            System.out.println("Student deactivated successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }
}