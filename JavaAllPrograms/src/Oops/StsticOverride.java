package Oops;

class test5 {
	static void get(int n) {
		System.out.println("Hello");
	}

	static void get(float a) {
		System.out.println("Welcome");
	}
}

public class StsticOverride {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		test5.get(1);
		test5.get(1.2f);
	}

}
