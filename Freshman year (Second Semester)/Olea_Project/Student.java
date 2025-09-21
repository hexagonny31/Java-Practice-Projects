package olea_project;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Student extends User {
    private CourseManager courseManager;
    private List<Course> enrolledCourses = new ArrayList<>();
    
    // Constructors
    public Student(String name, String password, String username, CourseManager courseManager) {
        super(name, password, username);
        this.courseManager = courseManager;
    }
    
    public Student(CourseManager courseManager) {
        System.out.println("[ STUDENT REGISTER ]");
        super();
        this.courseManager = courseManager;
    }

    @Override
    public void viewDashboard() {
        int choice;
        do {
            System.out.println("\n[ STUDENT DASHBOARD ]");
            System.out.println("Name: " + this.name);
            System.out.println("Username: " + this.username);

            System.out.println("\nEnrolled Courses:");
            int n = 1;
            for (Course c : enrolledCourses) {
                System.out.println(n++ + ". " + c.getTitle());
            }
            System.err.println("");
            
            System.out.println("""
                               1 - Student Panel
                               2 - Log-out""");
            choice = scan.nextInt();
            scan.nextLine();
            if (choice == 1) {
                studentPanel();
            }
        } while (choice != 2);
    }
    
    public void studentPanel() {
        int choice;
        do {
            System.out.println("\n[ STUDENT CONTROL PANEL ]");
            System.out.println("""
                               1 - Show available courses
                               2 - Enroll in a Course
                               3 - Drop a Course
                               4 - Go Back""");
            System.out.print("Enter choice: ");

            choice = scan.nextInt();
            scan.nextLine(); // consume leftover newline

            switch (choice) {
                case 1 -> {
                    System.out.println("\nAvailable Courses:");
                    for (Course course : courseManager.getAllCourses()) {
                        if (!enrolledCourses.contains(course)) {
                            System.out.println("- " + course.getTitle());
                        }
                    }
                }
                case 2 -> {
                    System.out.print("\nEnter course title to enroll: ");
                    String enrollTitle = scan.nextLine();
                    Course enrollCourse = courseManager.findCourseByTitle(enrollTitle);
                    if (enrollCourse != null) {
                        enroll(enrollCourse);
                    } else {
                        System.out.println("Course not found.");
                    }
                }
                case 3 -> {
                    System.out.print("\nEnter course title to drop: ");
                    String dropTitle = scan.nextLine();
                    Course dropCourse = courseManager.findCourseByTitle(dropTitle);
                    if (dropCourse != null) {
                        drop(dropCourse);
                    } else {
                        System.out.println("Course not found.");
                    }
                }
                case 4 -> System.out.println("Returning to dashboard...");
                default -> System.out.println("Invalid choice. Try again.");
            }
            System.out.println("");
        } while (choice != 4);
    }
 
    // Enroll in a course
    public void enroll(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            course.addStudent(this);
            System.out.println(name + " enrolled in " + course.getTitle() + " successfully!");
        }
    }
    // Drop a course
    public void drop(Course course) {
        if (enrolledCourses.remove(course)) {
            course.removeStudent(this);
            System.out.println(name + " dropped " + course.getTitle() + " successfully.");
        }
    }
}