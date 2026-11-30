package org.ifCondition;

import java.util.Scanner;

public class IfCondt {
public static void main(String[] args) {
	
	Scanner s = new Scanner(System.in);
	System.out.println("Enter a number");
	int a = s.nextInt();
	if(a>0) {
	System.out.println("Positive Number");
}else {
	System.out.println("Negative Number");
}
}
}