
package studentcourseregistration;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            RegistrationSystem system = new RegistrationSystem();
            
            int choice;
            
            do {
                System.out.println("\n================================");
                System.out.println(" Student Course Registration");
                System.out.println("================================");
                System.out.println("1. Add Student");
                System.out.println("2. Add Course");
                System.out.println("3. Display Available Courses");
                System.out.println("4. Register Student in Course");
                System.out.println("5. Display Registered Courses");
                System.out.println("6. Exit");
                
                System.out.print("Choose an option: ");
                choice = input.nextInt();
                input.nextLine();
                
                switch (choice) {
                    
                    case 1:
                        System.out.print("Enter Student ID: ");
                        String id = input.nextLine();
                        
                        System.out.print("Enter Student Name: ");
                        String name = input.nextLine();
                        
                        system.addStudent(id, name);
                        break;
                        
                    case 2:
                        System.out.print("Enter Course Code: ");
                        String code = input.nextLine();
                        
                        System.out.print("Enter Course Name: ");
                        String courseName = input.nextLine();
                        
                        system.addCourse(code, courseName);
                        break;
                        
                    case 3:
                        system.displayCourses();
                        break;
                        
                    case 4:
                        System.out.print("Enter Student ID: ");
                        String studentId = input.nextLine();
                        
                        System.out.print("Enter Course Code: ");
                        String courseCode = input.nextLine();
                        
                        system.register(studentId, courseCode);
                        break;
                        
                    case 5:
                        System.out.print("Enter Student ID: ");
                        String searchId = input.nextLine();
                        
                        system.displayStudentCourses(searchId);
                        break;
                        
                    case 6:
                        System.out.println("Thank you for using the system!");
                        break;
                        
                    default:
                        System.out.println("Invalid choice!");
                }
                
            } while (choice != 6);
        }
    }
}
