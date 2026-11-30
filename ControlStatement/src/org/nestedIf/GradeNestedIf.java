package org.nestedIf;

public class GradeNestedIf {
public static void main(String[] args) {
	int mark = 50;
	
		
	if(mark>=50) {
		if(mark>=90) {
		System.out.println("Grade A");
	}else{
		if(mark>=75) {
		System.out.println("Grade B");
	}else {
		System.out.println("Grade C");
	}
}
}else {
	System.out.println("Fail");
}
}
}


