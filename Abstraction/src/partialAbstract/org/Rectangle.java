package partialAbstract.org;

//child class
public class Rectangle extends Shape {

	@Override
	
	public void draw() {
		System.out.println("Rectangle Circle");

	}
	public static void main(String[] args) {
		Rectangle r = new Rectangle();
		r.draw();
	}
}
