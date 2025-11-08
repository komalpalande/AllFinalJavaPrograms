package Inheritance;

class A {
	A() {
		System.out.println("First Class");
	}

}

class B extends A {
	B() {
		System.out.println("Second Class");
	}
}

class C extends B {
	C() {
		System.out.println("Third Class");
	}
}

class D extends C {
	D() {
		System.out.println("Fourth Class");
	}
}

public class MultilevelInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		D t1 = new D();

	}

}
