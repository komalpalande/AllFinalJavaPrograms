package AccessSpecifier;

class test4 {
	int a = 10;

	void demo() {
		System.out.println("Private Method");
	}
}

public class PrivateAccess {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		test4 t1 = new test4();
		System.out.println("Private variable in another class " + t1.a);
		t1.demo();

	}

}
