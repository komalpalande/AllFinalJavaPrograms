package Inheritance;
class AB{
	static void show() {
		System.out.println("Static method in class AB");
	}
}
class CD extends AB{
	static void get() {
		System.out.println("Static method in class CD");

	}
}

public class StaticWithInheritance {

	public static void main(String[] args) {
		//AB.show();
		CD.get();
		CD.show();
		
	}

}
