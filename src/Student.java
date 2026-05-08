
public class Student {
	private String name;
	private double grade;
	
	public Student(String name, double grade) {
		this.name = name;
		this.grade = grade;
	}
 
	public String getName() {
		return name;
	}
	
	public double getGrade() {
		return grade;
	}
	
	public boolean isPassing() {
		return grade >= 50;
	}
	
	public void displayStudent() {
		System.out.println("Name: " + name);
		System.out.println("Grade: " + grade);
		System.out.println("Status: " + (isPassing() ? "Pass" : "Fail"));
		System.out.println("---------------------");
	}
}
