package org.phone;


public class PhoneInfo {

	private void PhoneName() {
		System.out.println("iphone");
	}
	private void phoneImeiNum() {
		System.out.println("0018276543VFD");
	}
	private void camera() {
		System.out.println("120MP");
	}
	private void storage() {
		System.out.println("500GB");
	}
	private void osName() {
		System.out.println("SnapDragon");
	}
	
	public static void main(String[] args) {
		PhoneInfo Details = new PhoneInfo();
		Details.PhoneName();
		Details.phoneImeiNum();
		Details.camera();
		Details.storage();
		Details.osName();
	}
		
	}