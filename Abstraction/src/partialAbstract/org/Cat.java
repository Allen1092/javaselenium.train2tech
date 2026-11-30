package partialAbstract.org;

//child class
public class Cat extends Animal {

	@Override
	public void sound() {
		System.out.println("Cats says Meow");
		
	}
public static void main(String[] args) {
    Cat c = new Cat();
    c.sound();
}
}
