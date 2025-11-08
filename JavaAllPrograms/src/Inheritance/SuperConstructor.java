package Inheritance;
class test22 {
	test22(int n) {
		this();
		System.out.println("Parant Constuctor  "+n);
	}
	test22() {
		this(4.5f);
		System.out.println("123");
	}
	test22(float a){
		System.out.println("Constructor "+a);
	}
}
class test23 extends test22 {

	test23() {
		super(4);
		
		System.out.println("Child Constructor");
	}

}

public class SuperConstructor {

	public static void main(String[] args) {
		test23 t1 = new test23();
	}

}
