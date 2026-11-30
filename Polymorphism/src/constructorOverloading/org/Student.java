package constructorOverloading.org;

public class Student {

	// Class and constructor name should be same and in one class we can create multiple constructor
	Student (){  // constructor name
		System.out.println("Default Constructor Called");
	}
	
	Student(String name){
		System.out.println("Parameterized Constructor called with Name:"+" "+name);
	}
	public static void main(String[] args) {
		Student s = new Student();
		Student s1 = new Student("Alice");
		
	}
}
