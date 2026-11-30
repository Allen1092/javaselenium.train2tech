package org.singleinheritance;

//child class
public class Dog extends Animals  {
private void bark() {
	System.out.println("Dog is barking");

}
public static void main(String[] args) {
	Animals a = new Animals();
	a.eating();
	Dog d = new Dog();
	d.bark();
			
}
}
