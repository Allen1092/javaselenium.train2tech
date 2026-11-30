package methodOverriding;

public class Circle extends Shape {
@Override
public void draw(String a) {
	System.out.println(a);
	super.draw("overided to Circle");
}
public static void main(String[] args) {
	Circle c =new Circle();
	c.draw("Circle is beign drawn");
}
}
