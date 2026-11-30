package org.college;
//child class
public class College {
private void collegename() {
	System.out.println("College Name: ABC College");

}
private void collegecode() {
	System.out.println("CollegeCode: ABC123");

}
private void collegerank() {
	System.out.println("College Rank: 10");

}
public static void main(String[] args) {
	
	College cl = new College();
	cl.collegename();
	cl.collegecode();
	cl.collegerank();
	
	Students det = new Students();
	det.sothindian();
	det.northindian();
}
}
