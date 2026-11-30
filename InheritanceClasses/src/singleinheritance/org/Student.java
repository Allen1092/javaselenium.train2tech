package singleinheritance.org;

//child class
//single inheritance
public class Student extends Person {
private void Mark() {
	int mark = 85;
	System.out.println("Marks is:"+" "+mark);
}
public static void main(String[] args) {
	Person p = new Person();
	p.Name();
	Student s = new Student();
	s.Mark();
}
}
