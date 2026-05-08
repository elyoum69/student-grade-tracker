
import java.util.ArrayList;

public class GradeManager {
	private ArrayList<Student> students;
	
	public GradeManager() {
		students = new ArrayList<>();
	}

	public void addStudent(String name, double grade) {
		Student student = new Student(name, grade);
		students.add(student);
		System.out.println("Student added successfully.");
	}
	
	public void displayAllStudents() {
		if (students.isEmpty()) {
			System.out.println("No students found.");
			return;
		}
		
		for (Student student : students) {
			student.displayStudent();
		}
	}
	
	public double calculateClassAverage() {
		if (students.isEmpty()) {
			return 0;
		}
		
		double total = 0;
    	for (Student student : students) {
			total += student.getGrade();
		}
		
		return total / students.size();
	}

}
