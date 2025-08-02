package StudentManagment;
import java.util.ArrayList;
import java.util.List;
public class StudentController {
	private final List<Student> students;
	private final StudentView studentView;
	public StudentController() {
		students=new ArrayList<>();
		studentView=new StudentView();
	}
	public void addStudent(Student student) {
		students.add(student);
	}
	public void displayStudents() {
		studentView.displayStudents(students);
	}
	public void createStudent() {
		Student student=studentView.createStudent();
		addStudent(student);
		System.out.println("Student added successfully");
	}

}