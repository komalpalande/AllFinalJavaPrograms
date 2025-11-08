package testing;
class test1{
	static String name="Sona";
	static void get() {
		//static method access only static variable
		System.out.println("Name of Student is "+name);
	}
	void display() {
		get();
	}
}
public class StaticMethod2 {

	public static void main(String[] args) {
		test1 a1= new test1();
		a1.display();
		test1.get();

	}

}
