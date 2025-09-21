package olea_project;
import java.util.ArrayList;
import java.util.List;

public class Course {
    private String title;
    private Instructor instructor;
    private final List<Student> students = new ArrayList<>();
            
    public Course(String title, Instructor instructor) {
        this.title = title;
        this.instructor = instructor;
        instructor.addCourse(this);
        System.out.println("Adding new course: " + title);
    }
    
    public String getTitle() {
        return title;
    }
    public List<Student> getStudents() {
        return students;
    }
    public Instructor getInstructor() {
        return instructor;
    }
    
    public void addStudent(Student student) {
        boolean exists = students.stream().anyMatch(s -> s.getUsername().equals(student.getUsername()));
        if (!exists) {
            students.add(student);
        }
    }
    public void removeStudent(Student student) {
        students.remove(student);
    }
}
