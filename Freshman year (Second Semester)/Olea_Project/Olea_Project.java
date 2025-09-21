package olea_project;

public class Olea_Project {
    public static void main(String[] args) {
        System.out.println("== Student Course Enrollment System ==");
        
        //  Initializing dependencies first.
        UserManager userManager = new UserManager();
        CourseManager courseManager = new CourseManager();
        
        //  Creating users.
        Student student1 = new Student(courseManager);
        Student student2 = new Student("Bob", "123", "stud2", courseManager);
        Instructor instructor1 = new Instructor(courseManager);
        Admin admin1 = new Admin("Mr. Smith", "admin", "admin", userManager, courseManager);
        
        //  Passing all users to UserManager class for adding, deleting, or listing.
        userManager.addUser(student1);
        userManager.addUser(student2);
        userManager.addUser(instructor1);
        userManager.addUser(admin1);
        
        //  Predefined courses with empty values.
        Course javaCourse = null;
        Course mathCourse = null;
        
        /*
            Creates a new object and goes through login() function first. If all
        arguments matches to one of the predefined User attributes, it continues
        through any action assigned and displays a dashboard last.
        */
        System.out.println("[ INSTRUCTOR LOGIN ]");
        User loggedInInstructor = userManager.login();
        if (loggedInInstructor instanceof Instructor) {
            javaCourse = new Course("Object Orriented Programming", instructor1);
            mathCourse = new Course("Engineering Data Analysis", instructor1);
            System.out.println("");
            courseManager.addCourse(javaCourse);
            courseManager.addCourse(mathCourse);
            loggedInInstructor.viewDashboard();
        }
        
        System.out.println("[ STUDENT LOGIN ]");
        User loggedInStudent = userManager.login();
        if (loggedInStudent instanceof Student student) {
            System.out.println("");
            student.enroll(javaCourse);
            loggedInStudent.viewDashboard();
        }
        
        User loggedInStudent2 = userManager.login("stud2", "123");
        if (loggedInStudent2 instanceof Student student) {
            System.out.println("");
            student.enroll(javaCourse);
            student.enroll(mathCourse);
            loggedInStudent2.viewDashboard();
        }
        
        User loggedInAdmin = userManager.login("admin", "admin");
        if (loggedInAdmin instanceof Admin) {
            loggedInAdmin.viewDashboard();
        }
        
        System.out.println("== END OF SESSION ==");
    }
}