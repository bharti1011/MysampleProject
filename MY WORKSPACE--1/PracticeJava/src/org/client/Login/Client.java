package org.client.Login;
import org.Amazon.Test.Login.*;
public class Client {
	public void clientId() {
		System.out.println("Client ID is 466");
	}
	public void clientName() {
		System.out.println("Client name is Online");
	}
	public static void main(String[] args) {
		Client c2=new Client();
		c2.clientId();
		c2.clientName();
		
		Employee e2=new Employee();
		e2.empID();
		e2.empName();
	}

}
