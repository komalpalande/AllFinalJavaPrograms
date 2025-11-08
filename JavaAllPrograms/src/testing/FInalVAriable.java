package testing;
final class abc{
	
}

class example// extends abc --> not extends final class
{
	final public void display() {
		System.out.println("final method");
	}
}

public class FInalVAriable extends example {
//	public void display() {
//		
//	}   //not override the final method
	

	public static void main(String[] args) {
		final int a = 20;
		//a = 50; /// cant declare fnal variable again
		System.out.println("Value of a is :"+a);

	}

}
