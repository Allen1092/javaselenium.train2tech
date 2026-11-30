package org.leapYear;

import java.util.Scanner;

public class LeapYearTask {
	
public static void main(String[] args) {
	Scanner s = new Scanner(System.in);
	System.out.println("Enter Year");
	int year = s.nextInt();
	
	if(year%400==0 || year%4==0 && year%100!=0) {
		System.out.println(year+" "+"is Leap year");
	}else {
		System.out.println(year+" "+"is not Leap year");
	}
	
//	int year = 2020;
//	System.out.println((year%400==0 || year%4==0 && year%100!=0)?year+" "+"is Leap Year":year+" "+"is Not Leap Year");
}
}

