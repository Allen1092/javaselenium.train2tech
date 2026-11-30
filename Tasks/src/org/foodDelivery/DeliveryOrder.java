package org.foodDelivery;

public class DeliveryOrder extends Order {
@Override
public void amount(int charge) {
	int amount = 1200;
	System.out.println("Total amount after charge is:"+" "+(amount+charge));
	super.amount(1200);
}
public static void main(String[] args) {
	DeliveryOrder d = new DeliveryOrder();
	d.orderID();
	d.amount(75);
}
}
