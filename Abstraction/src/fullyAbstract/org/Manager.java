package fullyAbstract.org;

public class Manager implements Employee {

	@Override
	public void calculateSalary() {
		System.out.println("Salary: 50000");
		
	}

	@Override
	public void displayDetails() {
		System.out.println("Name : john");
		
	}
public static void main(String[] args) {
	Manager m = new Manager();
	m.displayDetails();
	m.calculateSalary();
}
}
