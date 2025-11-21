package org.emp;

import org.company.Client;
import org.company.Company;
import org.project.Project;

public class Employee {
	private void empName() {
		System.out.println("Employee name is Sarah");
	}
	public static void main(String[] args) {
		Employee e1=new Employee();
		e1.empName();
		Company c1=new Company();
		c1.companyName();
		Client c2=new Client();
		c2.clientName();
		Project p=new Project();
		p.projectName();
	}
}
