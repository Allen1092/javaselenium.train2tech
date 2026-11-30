package org.ticketBooking;

public class FlightTicket extends Ticket {
	int FT = 4999;
	int AC = 1000;
	
@Override
public void basePrice() {
	
	System.out.println("Flight Ticket Price is:"+" "+FT);
	super.basePrice();
}
private void calculateFare() {
	System.out.println("Total Fare is"+" "+(FT+AC));

}
public static void main(String[] args) {
	FlightTicket t = new FlightTicket();
	t.ticketNumber();
	t.basePrice();
	t.calculateFare();
	
}
}
