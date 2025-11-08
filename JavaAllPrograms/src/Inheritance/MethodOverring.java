package Inheritance;
class test220{
	void get() {
		System.out.println("Get of test220");
	}
	
}
class test230 extends test220 {
	void get() {
		super.get();
		System.out.println("Get of test230");
	}
}

public class MethodOverring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		test230 t1=new test230();
		t1.get();
		

	}

}
