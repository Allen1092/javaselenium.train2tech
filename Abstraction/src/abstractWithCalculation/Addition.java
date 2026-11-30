package abstractWithCalculation;
//child class
public class Addition extends Operation{

@Override
public void calculate(int a, int b) {
	System.out.println("Sum is:"+" "+(a+b));
	
}
public static void main(String[] args) {
	Addition a = new Addition();
	a.calculate(15, 15);
	
}
}
