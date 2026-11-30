package methodOverriding;

public class Rectangle extends Circle {
	
	@Override
	public void draw(String a) {
		System.out.println(a);
		super.draw("Circle is beign drawn");
	}
	public static void main(String[] args) {
		Rectangle r =new Rectangle();
		r.draw("Rectangle is beign drawn");
	}
}
