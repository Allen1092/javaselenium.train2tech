package org.datatypes;

// 2 type of type casting
public class TypeCastingInDataTypes {
	//1.narrowing type cast--> larger to small convert-->manual we use casting operator-->data loss may occur
	//large to small order-->double-float-long-int-short-byte
double d = 100.123d;
int e = (int) d; //we use manually (int) as casting operator

private void res() {
	System.out.println(d);
	System.out.println(e);

}
public static void main(String[] args) {
	//2. widening type cast-->smaller to larger convert-->automatic no casting operator required-->no data loss
	// small to large order-->byte-short-int-long-float-double
	int a = 10;
	double b = a; // we dont use casting operator, its automatic
	char c = 'A';
	int f = c;
	
	System.out.println(a);
	System.out.println(b);
	System.out.println(c);
	System.out.println(f);
	
	TypeCastingInDataTypes det = new TypeCastingInDataTypes();
	det.res();
}
}
