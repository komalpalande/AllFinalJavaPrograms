package AccessSpecifier;

class demo {
	void display() {
		Protected p1 = new Protected();

		System.out.println("Protected in another class " + p1.a);

	}
}

public class Protected {
	protected int a = 10;

	protected void test() {
		System.out.println("Protected with in a class " + a);

	}

	public static void main(String[] args) {
		Protected p = new Protected();
		demo d1 = new demo();
		d1.display();
		p.test();
	}

}
