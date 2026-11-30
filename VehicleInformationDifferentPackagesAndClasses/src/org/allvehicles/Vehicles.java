package org.allvehicles;

import org.twowheeler.*;
import org.threewheeler.*;
import org.fourwheeler.*;

public class Vehicles {
private void vehicleNeccessary() {
	System.out.println("Vehicle is Neccessary for Transportation");

}

public static void main(String[] args) {
	Vehicles vs = new Vehicles();
	vs.vehicleNeccessary();
	TwoWheeler tw = new TwoWheeler();
	tw.bike();
	tw.cycle();
	ThreeWheeler tr = new ThreeWheeler();
	tr.auto();
	tr.rickshaw();
	FourWheeler fw = new FourWheeler();
	fw.bus();
	fw.car();
	fw.lorry();
}
}
