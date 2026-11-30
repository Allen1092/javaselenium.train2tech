package org.ticketBooking;

public class TrainTicket extends Ticket {
	int TT = 1880;
	int AC = 1000;
public void calculateFare() {
	System.out.println("Total Fare is"+" "+(TT+AC));

}
}
