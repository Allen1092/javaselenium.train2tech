package multilevelinheritance.org;

//child class
public class Son extends Father {
private void sons() {
	System.out.println("Child method called");

}
public static void main(String[] args) {
	Son s = new Son();
	s.grand();
	s.parent();
	s.sons();
}
}
