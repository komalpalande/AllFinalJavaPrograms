package Oops;
class test4
{
	int a;
	int b;
	String A;
	void get(int c,int d,String ab) {
		a=c;
		b=d;
		A=ab;
	}
	void display() {
		System.out.println(a);
		System.out.println(b);
		System.out.println(A);
	}
}

public class VariableMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
test4 t2= new test4 ();
t2.get(10, 12,"ABC");
t2.display();
	}

}
