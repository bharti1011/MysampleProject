package test.Interfacee;

public interface Readable {
	void read();

}
interface Writable {
	void write();
}
interface Storable {
	void store();
}
class File implements Readable, Writable, Storable {
	public void read() {
		System.out.println("I can read the file");
	}
	public void write() {
		System.out.println("I can write the file");
	}
	public void store() {
		System.out.println("I can store the file");
		
	}

	public static void main(String[] args) {
	File f = new File();
	f.read();
	f.write();
	f.store();
	}
}