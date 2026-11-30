package hierarchicalinheritance.org;

//child class 1
public class Circle extends Shape {
private void cir() {
	System.out.println("Circle method called");

}
public static void main(String[] args) {
	Circle r = new Circle();
	r.cir();
	r.shape();
}
}
