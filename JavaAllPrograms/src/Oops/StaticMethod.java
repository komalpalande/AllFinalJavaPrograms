package Oops;
class test2{
	static void get() {
		System.out.println("Hello");
	}
	void hefshine() {
		System.out.println("HefShine");
	}
	static void get(int a) {
		System.out.println("123");
	}
}

public class StaticMethod {
static void m1() {
	System.out.println("ABC");
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		test2 t1=new test2();
		test2.get();
		t1.hefshine();
		test2.get(4);
		m1();

	}

}
