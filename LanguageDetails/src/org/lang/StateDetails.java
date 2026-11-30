package org.lang;

//Child Class
public class StateDetails {

	private void States() {
		System.out.println("North-India");
		System.out.println("South-India");
	}
	public static void main(String[] args) {
		LanguageInfo li = new LanguageInfo();
		li.lang();
        StateDetails sd = new StateDetails();
        sd.States();
	}
}
