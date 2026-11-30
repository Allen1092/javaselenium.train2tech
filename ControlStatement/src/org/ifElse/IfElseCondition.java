package org.ifElse;

import java.util.Scanner;

public class IfElseCondition {
public static void main(String[] args) {
//	int a = 11;
//	if(a%2==0) {
//		System.out.println("Even Number");
//	}else if(a%2!=0) {
//		System.out.println("Odd Number");
//	}
	
	Scanner s = new Scanner(System.in);
	System.out.println("Enter Number");
	int a = s.nextInt();
	if(a%2==0){
		System.out.println("Even Number");
	}else if(a%2!=0) {
		System.out.println("Odd Number");
	}
}
}
