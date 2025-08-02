package StudentManagment;
import java.util.List;
import java.util.Scanner;
public class StudentView {
	private final Scanner scanner=new Scanner(System.in);
	
	public void displayStudents(List<Student> students) {
		System.out.println("\n--Student List---");
		for(Student student : students) {
			System.out.println("Name:"+student.getName());
			System.out.println("Age:"+student.getAge());
			System.out.println("ID:"+student.getId());
			System.out.println("--------------------------------------");
		}
	}
	public Student createStudent() {
		Student student=new Student();
		System.out.println("\n---Create New Student---");
		
		System.out.print("Enter student name");
		student.setName(scanner.nextLine());
		
		System.out.print("Enter student age:");
		student.setAge(scanner.nextInt());
		scanner.nextLine();
		
		System.out.print("Enter student Id:");
		student.setId(scanner.nextLine());
			
	    return student;
	}

}