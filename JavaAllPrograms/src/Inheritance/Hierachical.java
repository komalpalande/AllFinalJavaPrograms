package Inheritance;
class P{
	P() {
		System.out.println("Class1");
	}
}
class Q extends P{
	Q() {
		System.out.println("Class2");
	}
	
}
class R extends Q{
	R() {
		System.out.println("Class3");
	}
	
}
class S extends Q{
	S() {
		System.out.println("Class4");
	}
	
}

public class Hierachical {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		R o1=new R();
		
		S o2=new S();
		


	}

}
