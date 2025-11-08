package Oops;

class test8 {
	void get(int a) {
		System.out.println("get"+" "+a);
	}

	void display() {
		System.out.println("get calling under display");
		this.get(2);
		
	}

	

	void get1() {
		System.out.println("display calling under get1 ");
		display();
	}
}

public class This_Method {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		test8 t1 = new test8();

		t1.get1();
	}

}
