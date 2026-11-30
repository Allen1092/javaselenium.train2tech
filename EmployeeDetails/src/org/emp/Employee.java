package org.emp;

public class Employee {
	
private void empid() {
	System.out.println(123);
}
private void empName() {
	System.out.println("Dinesh");
}
private void empDob() {
	System.out.println("11-11-1990");
}
private void empPhone() {
	System.out.println(123456789);
}
private void empEmail() {
	System.out.println("allen@gmail.com");
}
private void empAddress() {
	System.out.println("chennai");
}
public static void main(String[] args) {
	Employee Details = new Employee();
			Details.empid();
			Details.empName();
			Details.empDob();
			Details.empPhone();
			Details.empEmail();
			Details.empAddress();
	
}
}

