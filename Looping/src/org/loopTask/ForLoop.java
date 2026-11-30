package org.loopTask;

public class ForLoop {
public static void main(String[] args) {
	
	//PRINT NUMBERS 1 TO 10
	
//	for(int i=1; i<=10; i++) {
//		System.out.println(i);
//	}
	
	//PRINT EVEN NUMBERS
	
//	for(int i=2; i<=20; i+=2) {
//		System.out.println(i);
//	}
	
	//REVERSE COUNTING, as per task its not stopping because we use increment instead of decrement
	
//	for(int i=10; i>=1; i--) {
//		System.out.println(i);
//	}
	
	//SUM OF NUMBERS--AS PER TASK FIND SYNTAX ERROR is extra semicolon after for for loop so it ll stop for loop and we cannot access "i" outside
	
//	int sum = 0;
//	for (int i=1; i<=10; i++) {
//		sum = sum + i;
//		//sum +=(i); use this also
//	}
//	System.out.println("sum of 1 to 10 is"+" "+sum);
	
	//WHILE LOOP --AS PER TASK FIND ERROR - is we didnt use increment so it keep on print 1
	
//	int i=1;
//	while(i<=5) {
//		System.out.println(i);
//		i++;
//	}
	
	//PRINT MULTIPLICATION TABLE - TASK ERROR IS INSTEAD INCREMENT THEY USE DECREMENT
	
//	int num = 5;
//	for (int i=1; i<=10; i++) {
//		System.out.println(num+"*"+i+"="+(num*i));
//	}
	
	//ODD NUMBER PRINTING - TASK ERROR IS IN CONDT WE USE NOT EQUAL OPERATOR INSTAED OF EQUAL OPERATOR
	
//	for(int i=1; i<=20; i+=2) {
//		if(i%2 !=0) {
//			System.out.println(i);
//		}
//	}
//	
	//DO WHILE LOOP - TASK ERROR IS INSTEAD OF INCREMENT THEY USE DECREMENT
	
	int i = 1;
	
	do {
		System.out.println(i);
		i++;
	}
	while(i<=5);
}
}
