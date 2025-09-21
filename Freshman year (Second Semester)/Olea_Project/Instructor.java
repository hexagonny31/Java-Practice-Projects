package olea_project;

import java.util.ArrayList;
import java.util.List;

public class Instructor extends User {
    private CourseManager courseManager;
    private List<Course> coursesTaught = new ArrayList<>();

    // Constructors
    public Instructor(String name, String password, String username, CourseManager courseManager) {
        super(name, password, username);
        this.courseManager = courseManager;
    }
    
    public Instructor(CourseManager courseManager) {
        System.out.println("[ INSTRUCTOR REGISTER ]");
        super();
        this.courseManager = courseManager;
    }

    @Override
    public void viewDashboard() {
        int choice;
        do {
            System.out.println("[ INSTRUCTOR DASHBOARD ]");
            System.out.println("Name: " + this.name);
            System.out.println("Username: " + this.username);

            System.out.println("\nCourses Teaching:");
            int n = 1;
            for (Course c : coursesTaught) {
                System.out.println(n++ + ". " + c.getTitle());
            }
            
            System.out.println("""
                               \n1 - Instructor Panel
                               2 - Log-out""");
            choice = scan.nextInt();
            scan.nextLine(); // consume leftover newline
            if (choice == 1) {
                instructorPanel();
            }
        } while (choice != 2);
    }
    
    public void instructorPanel() {
        int choice;
        do {
            System.out.println("\n[ INSTRUCTOR CONTROL PANEL ]");
            System.out.println("""
                               1 - Add Existing Course to Teach
                               2 - Remove a Course from Teaching
                               3 - Go Back""");
            System.out.print("Enter choice: ");
            choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.println("\nAvailable Courses:");
                    for (Course course : courseManager.getAllCourses()) {
                        System.out.println("- " + course.getTitle());
                    }
                    System.out.print("Enter course title to teach: ");
                    String titleToTeach = scan.nextLine();
                    Course courseToTeach = courseManager.findCourseByTitle(titleToTeach);

                    if (courseToTeach != null) {
                        if (!coursesTaught.contains(courseToTeach)) {
                            coursesTaught.add(courseToTeach);
                            System.out.println("Course assigned to you!");
                        } else {
                            System.out.println("You are already teaching this course.");
                        }
                    } else {
                        System.out.println("Course not found.");
                    }
                }
                case 2 -> {
                    System.out.print("\nEnter course title to remove from teaching: ");
                    String titleToRemove = scan.nextLine();
                    Course courseToRemove = courseManager.findCourseByTitle(titleToRemove);

                    if (courseToRemove != null && coursesTaught.contains(courseToRemove)) {
                        coursesTaught.remove(courseToRemove);
                        System.out.println("Course removed from your teaching list!");
                    } else {
                        System.out.println("You are not teaching this course or it doesn't exist.");
                    }
                }
                case 3 -> System.out.println("Returning to dashboard...");
                default -> System.out.println("Invalid choice. Try again.");
            }
            System.out.println("");
        } while (choice != 3);
    }
    
    // Assign a course
    public void addCourse(Course course) {
        coursesTaught.add(course);
    }
}