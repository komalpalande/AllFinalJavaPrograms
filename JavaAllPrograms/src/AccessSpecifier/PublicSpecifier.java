package AccessSpecifier;

class test1{
 int a=10;
	 void display() {
		System.out.println("value of a in the class "+a);
		PublicSpecifier a = new PublicSpecifier();
		System.out.println("Value of b in another class "+a.b);
	}
}

public class PublicSpecifier {
	public int b=15;
	
	public void set() {
		System.out.println("Public method");
	}
	public static void main(String[] args) {
		test1 t1=new test1();
		t1.display();
		System.out.println("Value of a in another class "+t1.a);
		

	}

}
