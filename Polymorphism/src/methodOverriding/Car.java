package methodOverriding;

//child class
public class Car extends Vehicle {

	public void run(String a) {
		System.out.println("Car is:"+" "+a);
		super.run("Running");
	}
public static void main(String[] args) {
	Car c = new Car();
	c.run("Beautiful");
}
}
