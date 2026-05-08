
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		GradeManager manager = new GradeManager();
		
		int choice;
		
		do {
			System.out.println("\n===== STUDENT GRADE TRACKER =====");
			System.out.println("1. Add Student");
			System.out.println("2. Display Students");
			System.out.println("3. Show Class Average");
			System.out.println("4. Exit");
			System.out.print("Enter choice: ");
			
			choice = input.nextInt();
			input.nextLine();
			
			switch (choice) {
			case 1:
				System.out.print("Enter Student name: ");
				String name = input.nextLine();
				
				System.out.print("Enter grade: ");
				double grade = input.nextDouble();
				
				manager.addStudent(name, grade);
				
				break;
				
			case 2:
				
				manager.displayAllStudents();
				
				break;
				
				
			case 3:
				
				double average = manager.calculateClassAverage();
				
				System.out.println("Class Average: " + average);
				
				break;
				
			case 4:
				
				System.out.println("Exiting program...");
				
				break;
				
			default:
				
				System.out.println("Invalid choice");
				
			}
		

		} while (choice != 4);
		
	input.close();
	}
}
