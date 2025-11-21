package org.comp;

public class Desktop extends Computer {
		public void desktopSize() {
			System.out.println("Desktop size is 32'");
		}
		public static void main(String[] args) {
			Desktop d=new Desktop();
			d.desktopSize();
			d.computerModel();
			
		}

}
