package org.smartHome;

public class SmartFan extends SmartDevice {

	@Override
	public void turnOn() {
		System.out.println("Fan turn On");
	}
	@Override
		public void turnOff() {
			System.out.println("Fan turn off");
		}
	public static void main(String[] args) {
		SmartFan s = new SmartFan();
		s.turnOn();
		s.turnOff();
		
	}
}
