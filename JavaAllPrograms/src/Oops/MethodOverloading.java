package Oops;
class test{
	void get() {
		System.out.println("Hello");
	}
	void get(char a) {
		System.out.println("HefShine");
	}
	void get(float n) {
		System.out.println("WelCome");
	}
	void get(int b) {
		System.out.println("ABC");
	}
}

public class MethodOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		test t1=new test();
		t1.get();
		t1.get('a');
		t1.get(1.5f);
		t1.get(34);
		

	}

}
