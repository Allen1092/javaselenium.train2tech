package abstractAndNonAbstract.org;

//child class
public class Bike extends Vehicle {

 @Override
public void start() {
	System.out.println("Bike Started");
	
}
 public static void main(String[] args) {
	Bike b = new Bike();
	b.stop();
	b.start();
}
}
