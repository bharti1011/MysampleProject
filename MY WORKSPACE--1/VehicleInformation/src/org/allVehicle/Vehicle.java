package org.allVehicle;
import org.twoWheeler.TwoWheeler;
import org.threeWheeler.ThreeWheeler;
import org.fourWheeler.FourWheeler;

public class Vehicle {
	private void vehicleNecessary() {
		System.out.println("Necessary Vehicle");
	}
	public static void main(String[] args) {
		Vehicle v=new Vehicle();
		v.vehicleNecessary();
		TwoWheeler t=new TwoWheeler();
		t.bike();
		t.cycle();
		ThreeWheeler t1=new ThreeWheeler();
		t1.auto();
		FourWheeler f=new FourWheeler();
		f.bus();
		f.car();
		f.lorry();	
	}
}
