package Inheritance;

class test25 {
	void get1() {
		System.out.println("class test25 ");
	}

	void show1() {
		System.out.println("show1");
	}
}

class test26 {
	test25 tt = new test25();


	void get2() {

		System.out.println("class test26");
	}

	void show2() {
		System.out.println("show2");
	}

}

class test27 {
//	test25 tt = new test25();
	test26 t1 = new test26();

	void get3() {
		System.out.println("class test27 ");
	}

	void show3() {
		System.out.println("show3");
	}
}

public class Agreegation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		test27 t = new test27();
		t.t1.tt.get1();
		t.t1.tt.show1();
		t.t1.get2();
		t.t1.show2();
		t.get3();
		t.show3();

	}

}
