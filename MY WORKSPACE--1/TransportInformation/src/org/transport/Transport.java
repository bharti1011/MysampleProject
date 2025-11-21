package org.transport;
import org.road.Road;
import org.air.Air;
import org.water.Water;
import org.road.Road;
public class Transport {
	private void transportForm() {
		System.out.println("Transport Form");
	}
	public static void main(String[] args) {
		Transport t=new Transport();
		t.transportForm();
		Road r=new Road();
		r.bus();
		r.car();
		r.cycle();
		r.bike();		
		Air a=new Air();
		a.aeroPlane();
		a.heliCopter();
		Water w=new Water();
		w.boat();
		w.ship();
		
			
	}
}
