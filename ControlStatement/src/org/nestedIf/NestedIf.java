package org.nestedIf;

import java.util.Scanner;

public class NestedIf {
public static void main(String[] args) {
//	int age = 18;
//	boolean citizenStatus = true;
	
	Scanner s = new Scanner(System.in);
	System.out.println("Enter age");
	int age = s.nextInt();
	System.out.println("Enter Citizen Status");
	boolean citizenStatus = s.hasNext();
	
	if(age>=18) {
		if(citizenStatus = true) {
			System.out.println("Eligible for Vote");
		}else {
			System.out.println("Not Eligible for Vote: citizen is false");
		}

	}else {
		System.out.println("Not eligible: age is below 18");
	}
}
}


