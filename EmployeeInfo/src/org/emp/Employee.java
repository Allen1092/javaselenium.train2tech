package org.emp;

import org.client.*;
import org.company.*;
import org.project.*;

public class Employee {

	private void empName() {
		
		System.out.println("Employee Name : Allen");

	}
	
	public static void main(String[] args) {
		Employee ep = new Employee();
		ep.empName();
		Company cy = new Company();
		cy.compName();
		Client cl = new Client();
		cl.clientName();
		Project pt = new Project();
		pt.projectName();
		
	}
}
