package testing;
import AccessSpecifier.PublicSpecifier;

public class demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PublicSpecifier as=new PublicSpecifier();
		System.out.println("Value of b in outside the package "+as.b);
		as.set();

	}

}
