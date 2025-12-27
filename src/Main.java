import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.PersonService;
import com.airtribe.learntrack.ui.CourseUI;
import com.airtribe.learntrack.ui.EnrollmentUI;
import com.airtribe.learntrack.ui.StudentUI;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        StudentRepository studentRepo = new StudentRepository();
        PersonService studentService = new PersonService(studentRepo);
        StudentUI studentUI = new StudentUI(studentService);

        CourseRepository courseRepo = new CourseRepository();
        CourseService courseService = new CourseService(courseRepo);
        CourseUI courseUI = new CourseUI(courseService);

        EnrollmentRepository enrollmentRepo = new EnrollmentRepository();
        EnrollmentService enrollmentService = new EnrollmentService(enrollmentRepo, studentRepo, courseRepo);
        EnrollmentUI enrollmentUI = new EnrollmentUI(enrollmentService);

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n==== Main Menu ====");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("0. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> studentUI.showMenu();
                case 2 -> courseUI.showMenu();
                case 3 -> enrollmentUI.showMenu();
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}