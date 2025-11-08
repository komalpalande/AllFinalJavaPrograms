package testing;
import AccessSpecifier.Protected;

public class Protected1 extends Protected{
	void set() {
		
		System.out.println("Protected varibale in another package "+a);
	}

	public static void main(String[] args) {
		Protected1 p1=new Protected1();
		p1.set();
		p1.test();

	}

}
