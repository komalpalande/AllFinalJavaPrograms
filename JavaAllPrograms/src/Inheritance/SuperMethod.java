package Inheritance;

class test20 {
	void get1() {
		
		System.out.println("get");
	}

}

class test21 extends test20 {
	void get() {
		super.get1();
		super.get1();
		get1();//When there is same name of methods in 
		System.out.println("get1");
	}
}

public class SuperMethod {

	public static void main(String[] args) {
		test21 t1 = new test21();
		t1.get();
	}

}
