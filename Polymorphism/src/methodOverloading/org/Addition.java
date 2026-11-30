package methodOverloading.org;

//MethodOverLoading --> Same Class and Same Method with different arguments, compile time means method overloading
public class Addition {
//Program using void, void means do not return anything, just print the sysout actions
	private void add(int a,int b) {
		System.out.println("Sum of two integers is:"+" "+(a+b));
		this.add(10, 20, 30);
	}
	private void add(int a, int b , int c ) {
		System.out.println("Sum of two integers is:"+" "+(a+b+c));
       this.add(12.2, 11.1);
	}
	private void add(double a, double b) {
		System.out.println("Sum of two double is:"+" "+(a+b));

	}
	public static void main(String[] args) {
		Addition ad = new Addition();
		ad.add(10, 20);
	    ad.add(10, 20, 30); // instead of calling like this, we can use "this" keyword like above
    	ad.add(12.2, 11.1);
	}
// program using Return type, return type maybe anything(int,sring,double..etc)
	
//	private int add(int a,int b) {
//		return a+b;
//	}
//	private int add(int a, int b , int c ) {
//		return a+b+c;
//	}
//	private double add(double a, double b) {
//		return a+b;
//
//	}
//	public static void main(String[] args) {
//		Addition ad = new Addition();
//		System.out.println("Sum of two integers is:"+" "+ad.add(10, 20));
//		System.out.println("Sum of two integers is:"+" "+ad.add(10, 20, 30));
//		System.out.println("Sum of two integers is:"+" "+ad.add(10.1, 20.2));
//		
//	}
}
