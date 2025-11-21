package org.phone;
import org.phone.ExternalStorage;
public class InternalStorage {
	public void processorName() {
		System.out.println("Processor Name is Apple");
	}
	public void ramSize() {
		System.out.println("Ram Size is 32 GB");
	}
	public static void main(String[] args) {
		InternalStorage i=new InternalStorage();
		i.processorName();
		i.ramSize();
		ExternalStorage e=new ExternalStorage();
		e.size();
	}

}
