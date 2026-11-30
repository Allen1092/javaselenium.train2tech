package org.universityManagement;

public class Department extends College {

public void depName() {
	System.out.println("Department is automation testing");
	
}
public static void main(String[] args) {
	Department d = new Department();
	d.universityName();
	d.collegeName();
	d.depName();
}
}
