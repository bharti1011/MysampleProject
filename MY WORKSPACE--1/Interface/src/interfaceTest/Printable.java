package interfaceTest;

interface Printable {
	void display();
	}
interface Showable {
	void display();
}
class Document implements Printable, Showable {

	@Override
	public void display() {
		System.out.println("Display result");
		
	}
public static void main(String[] args) {
	Document d = new Document();
	d.display();
}
}
	
