package compileOverloading.org;

public class Calculation {
	
private void calculated(int a, int b) {
 System.out.println("Addition Result is:"+" "+(a+b));	
}
private void calculated(int a, int b, int c) {
	System.out.println("Multiplication Result is"+" "+ (a*b+c));

}
public static void main(String[] args) {
	Calculation c = new Calculation();
	c.calculated(10, 10);
	c.calculated(5, 5, 25);
}
}
