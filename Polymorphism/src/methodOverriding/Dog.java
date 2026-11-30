package methodOverriding;

public class Dog extends Animal {
	
public void makeSound(String a) {
	System.out.println("Dog says:"+" "+a);
    super.makeSound("Bark"); // instead of object creation, different class method calling we use super keyword, same class we use this keyword
}
public static void main(String[] args) {
	Dog d = new Dog();
      d.makeSound("dog is barking");
}
}