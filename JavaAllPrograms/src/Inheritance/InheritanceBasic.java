package Inheritance;

class test12345 {
	void show() {
		System.out.println("show");
	}
}

class test1234 extends test12345 {
	void get() {
		System.out.println("Get");
	}
}

public class InheritanceBasic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
test1234 t1 =new test1234();
t1.get();
t1.show();
	}

}
