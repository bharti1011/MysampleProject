package org.Company;

public class CompanyInfo {
		private void companyName() {
			System.out.println("Company name is HCL");
		}
		private void companyId() {
			System.out.println("Company ID is 724766");
		}
		private void companyAddress() {
			System.out.println("Company Address is Sholinganallur");
		}
		public static void main(String[] args) {
			CompanyInfo c=new CompanyInfo();
			c.companyName();
			c.companyId();
			c.companyAddress();
		}
}
