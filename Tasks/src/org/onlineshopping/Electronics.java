package org.onlineshopping;

public class Electronics {
	
private void warrantPeriod() {
	System.out.println("Product warrant period is: 2 years");
}

public static void main(String[] args) {
	Product p = new Product();
	p.productID();
	p.price();
	Electronics e = new Electronics();
	e.warrantPeriod();
	
}
}
