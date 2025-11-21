package org.Phone;

public class PhoneInfo {
	private static PhoneInfo p;
	private void phoneName() {
		System.out.println("Phone name is Applle");
	}
	private void phoneImeiNum(){
		System.out.println("Phone IMEI number is 126899");
	}
	private void Camera() {
		System.out.println("Camer is 64MP");
	}
	private void storage() {
		System.out.println("Storage is 542 MB");
	}
	private void osName () {
		System.out.println("OS name is Apple");
	}
	public static void main(String[] args) {
		PhoneInfo.p=new PhoneInfo();
		p.phoneName();
		p.phoneImeiNum();
		p.Camera();
		p.storage();
		p.osName();
		
	}

}
