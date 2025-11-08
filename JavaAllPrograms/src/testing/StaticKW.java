package testing;
class Static{
	static float pi=3.14444f;
	void abc() {
		System.out.println("value is pi is"+pi);
	}
}

public class StaticKW {

	public static void main(String[] args) {
		Static n1=new Static();
		n1.abc();
		System.out.println("value of pi outside the calss is"+Static.pi);

	}

}
