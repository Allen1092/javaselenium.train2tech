package org.datatypes;

public class DataTypes {
	byte aa = 10;
	short ab = 1000;
	int ac = 1000000000;
	long ad = 1000000000000000000l;
	float ae = 1233333.1222f;
	double af = 1001.0000000000000000000000000000000d;
	char ai = '3';
	boolean ag = false;
	int roll = 101;
	String name = "Alice";
	double mark = 85.5d;
	boolean pass = true;
	
	private void primitivedatatype() {
		System.out.println("Byte Value is:"+" "+ aa);
		System.out.println("Short Value is:"+" "+ ab);
		System.out.println("int Value is:"+" "+ ac);
		System.out.println("long Value is:"+" "+ ad);
		System.out.println("float Value is:"+" "+ ae);
		System.out.println("double Value is:"+" "+ af);
		System.out.println("char Value is:"+" "+ ai);
		System.out.println("boolean Value is:"+" "+ ag);
	}
	
	private void studentDetails() {
		System.out.println("Student Roll No:"+" "+roll);
		System.out.println("Student Name:"+" "+name);
		System.out.println("Student Mark:"+" "+mark);
		System.out.println("Student Pass:"+" "+pass);
	}
public static void main(String[] args) {
	int A = 25;
	System.out.println("Interger Value is:"+ A);
	double B = 12.75d;
	System.out.println("Double value is"+ B);
	char C = '1';
	System.out.println("Char Value is"+ C);
	boolean D = true;
	System.out.println("Boolean value is"+ D);
	DataTypes det = new DataTypes();
	det.primitivedatatype();
	det.studentDetails();
	System.out.println("Size of byte:"+" "+ Byte.MIN_VALUE);
	System.out.println("Size of byte:"+" "+ Byte.MAX_VALUE);
	System.out.println("Size of long:"+" "+ Long.MIN_VALUE);
	System.out.println("Size of long:"+" "+ Long.MAX_VALUE);
	System.out.println("Size of byte:"+" "+ Float.MIN_VALUE);
	System.out.println("Size of byte:"+" "+ Float.MAX_VALUE);
	System.out.println("Size of byte:"+" "+ Double.MIN_VALUE);
	System.out.println("Size of byte:"+" "+ Double.MAX_VALUE);;
}

}
