package Interface;

interface test1 {
	void get();

	void show();

	static void m1() {
		System.out.println("Static");
	}

	default void m3() {
		System.out.println("M3");
	}
}

class test2 implements test1 {
	public void get() {
		System.out.println("Get");
	}

	public void show() {
		System.out.println("Show");
	}
}

class test3 extends test2 {
	void m2() {
		System.out.println("M2");
	}
}

public class Interface1 {

	public static void main(String[] args) {
		test3 t1 = new test3();
		t1.get();
		t1.show();
		test1.m1();
		t1.m2();
		t1.m3();
	}

}
