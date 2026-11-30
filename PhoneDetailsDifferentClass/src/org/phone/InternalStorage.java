package org.phone;
//child class
public class InternalStorage {
private void procesor() {
	System.out.println("Processor: Snapdragon processor");
}
private void ramsize() {
	System.out.println("Ram Size: 8GB");

}
public static void main(String[] args) {
	ExternalStorage es = new ExternalStorage();
	es.size();
	InternalStorage is = new InternalStorage();
	is.procesor();
	is.ramsize();
}
}
