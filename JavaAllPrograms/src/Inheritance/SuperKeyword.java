package Inheritance;
class ABC{
	int a=10;
	
}
class PQR extends ABC{
	int a=20;
	void method() {
		System.out.println(super.a);
		System.out.println(a);
	}
}

public class SuperKeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PQR obj =new PQR();
		obj.method();

	}

}
