package StudentManagment;
import java.util.Scanner;

public class Main {
    public static void main(String args[]) {
        StudentController controller = new StudentController();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("---Student Management System");
            System.out.println("1. Create student");
            System.out.println("2. View student");
            System.out.println("3. Exit");
            System.out.println("4. Default");
            System.out.println("Enter choice");
            
            int choice = scanner.nextInt();
            scanner.nextLine();  
            
            switch (choice) {
                case 1:
                    controller.createStudent();
                    break;
                case 2:
                    controller.displayStudents();
                    break;
                case 3:
                    System.out.println("Exiting application");
                default:
                    System.out.println("Invalid choice");
            }
        }

    }
}