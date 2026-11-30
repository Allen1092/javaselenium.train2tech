package fullyAbstract.org;

public class Light implements Appliance {

	@Override
	public void turnOn() {
		System.out.println("Light is turned on");
		
	}
public static void main(String[] args) {
	Light l = new Light();
	l.turnOn();
}
}
