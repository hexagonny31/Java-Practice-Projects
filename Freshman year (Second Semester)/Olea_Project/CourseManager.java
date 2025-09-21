package olea_project;
import java.util.ArrayList;
import java.util.List;

//  Dependecy for adding courses and deleting courses.
public class CourseManager {
    private List<Course> courses = new ArrayList<>();

    public void addCourse(Course course) {
        courses.add(course);
    }
    public void deleteCourse(Course course) {
        courses.remove(course);
    }

    public List<Course> getAllCourses() {
        return courses;
    }
    
    public Course findCourseByTitle(String title) {
        for (Course course : courses) {
            if (course.getTitle().equalsIgnoreCase(title)) {
                return course;
            }
        }
        return null; // If not found
    }
}