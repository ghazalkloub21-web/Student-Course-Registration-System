
package studentcourseregistration;

import java.util.ArrayList;
import java.util.List;

public class RegistrationSystem {

    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();

    public void addStudent(String id, String name) {

        for (Student s : students) {
            if (s.getId().equals(id)) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(new Student(id, name));
        System.out.println("Student added successfully!");
    }

    public void addCourse(String code, String name) {

        for (Course c : courses) {
            if (c.getCode().equals(code)) {
                System.out.println("Course already exists!");
                return;
            }
        }

        courses.add(new Course(code, name));
        System.out.println("Course added successfully!");
    }

    public void displayCourses() {

        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        for (Course c : courses) {
            System.out.println(c);
        }
    }

    public void register(String studentId, String courseCode) {

        Student student = null;
        Course course = null;

        for (Student s : students) {
            if (s.getId().equals(studentId)) {
                student = s;
            }
        }

        for (Course c : courses) {
            if (c.getCode().equals(courseCode)) {
                course = c;
            }
        }

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        if (course == null) {
            System.out.println("Course not found!");
            return;
        }

        if (student.getRegisteredCourses().contains(course)) {
            System.out.println("Already registered!");
            return;
        }

        student.addCourse(course);
        System.out.println("Registration successful!");
    }

    public void displayStudentCourses(String studentId) {

        for (Student s : students) {

            if (s.getId().equals(studentId)) {

                if (s.getRegisteredCourses().isEmpty()) {
                    System.out.println("No registered courses.");
                    return;
                }

                for (Course c : s.getRegisteredCourses()) {
                    System.out.println(c);
                }

                return;
            }
        }

        System.out.println("Student not found!");
    }
}
