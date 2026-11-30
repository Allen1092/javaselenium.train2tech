package abstractWithConstructor;
//child class
public class Student extends Person {
	public void Person(){
		System.out.println("Student Object Created");
	}
public static void main(String[] args) {
	Student s = new Student();
	s.Person();
}
}
