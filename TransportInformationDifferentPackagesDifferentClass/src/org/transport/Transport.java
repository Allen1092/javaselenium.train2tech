package org.transport;

import org.air.Air;
import org.road.Road;
import org.water.Water;

public class Transport {
private void transportForm() {
	System.out.println("TransportForm");

}
public static void main(String[] args) {
	Transport ts = new Transport();
	ts.transportForm();
	Road rd = new Road();
	rd.bike();
	rd.bus();
	rd.car();
	Air ar = new Air();
	ar.aeroplane();
	ar.helicopter();
	Water wr = new Water();
	wr.boat();
	wr.ship();
}
}
