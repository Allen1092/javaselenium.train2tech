package methodOverloading.org;

public class Addition2 {

	private void area(int a, int b) {
		System.out.println("Area of Square:"+" "+(a*b));

	}
	private void area(int a, int b, int c, int d) {
		System.out.println("Area of Rectangle:"+" "+(a+b+c+d));

	}
	public static void main(String[] args) {
		Addition2 aa = new Addition2();
		aa.area(5, 5);
		aa.area(5, 5, 5, 5);
		
	}
}

