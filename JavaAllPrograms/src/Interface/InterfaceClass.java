package Interface;

public class InterfaceClass implements intface1, intface2, intface3, intface4, intface5 {

	
	public void m5() {
		System.out.println("m5");
	}

	
	public void m4() {
		System.out.println("m4");
	}

	public void m3() {
		System.out.println("m3");
	}

	
	public void m2(int a) {
		System.out.println("m2");

	}
	public void m2(int a,int b) {
		System.out.println("m22");

	}
	

	public void m1(int n) {
		System.out.println("m1");
	}

	public static void main(String[] args) {
		InterfaceClass o1 = new InterfaceClass();
		o1.m1(1);
		o1.m2(2);
		o1.m2(1,2);
		o1.m3();
		o1.m4();
		o1.m5();

	}

}
