package org.ifElseIfElse;

import java.util.Scanner;

public class IfElseIfElse {
public static void main(String[] args) {
	
	int a = 171;
	int b = 161;
	int c = 151;
	
// Scanner s = new Scanner(System.in);
//    System.out.println("Enter First Number");
//    int a = s.nextInt();
//	System.out.println("Enter Second Number");
//	int b = s.nextInt();
//	System.out.println("Enter Third Number");
//    int c = s.nextInt();
	
	if(a>b && a>c) {
		System.out.println("largest number is"+" "+a);
	}
  else if(b>a&&b>c) {
			System.out.println("largest number is"+" "+b);
		}
  else {
	  System.out.println("largest number is"+" "+c);
  }
	}
}


