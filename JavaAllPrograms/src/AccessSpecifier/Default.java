package AccessSpecifier;
class A{

int b=10;
	void AB() {
		System.out.println("Default variable in class"+b);
	}
	
}

public class Default {
	int a=10;
	void get() {
		System.out.println("Default variable in same class "+a);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Default d=new Default();
		A a=new A();
		a.AB();
		d.get();
		System.out.println("Defautl variable in another class "+a.b);

	}

}
