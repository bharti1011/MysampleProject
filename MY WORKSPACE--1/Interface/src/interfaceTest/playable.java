package interfaceTest;

interface playable {
	void play();
}
class Guitar implements playable {

	@Override
	public void play() {
		System.out.println("ting");
	}
	
}
class Piano implements playable {

	@Override
	public void play() {
		System.out.println("tinginin"); 
	}
public static void main(String[] args) {
	Guitar g = new Guitar();
	g.play();
	Piano p =new Piano();
	p.play();
}
}

