package org.network;
import org.network.*;
public class Wifi {
	public void wifiName() {
		System.out.println("WifiName is Jio");
	}
	public static void main(String[] args) {
		Wifi w=new Wifi();
		w.wifiName();
		Lan l=new Lan();
		l.lanName();
		Wireless w1=new Wireless();
		w1.modamName();
	}
}
