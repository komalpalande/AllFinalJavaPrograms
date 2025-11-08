package Oops;

import java.util.Scanner;

class test3{
	void sub(int a,int b) {
		System.out.println("Sub= "+((a-b)));
	}
	void mul(int c,int d) {
		System.out.println("Mul= "+c*d);
	}
	void div(int e,int f) {
		System.out.println("Div= "+e/f);
	}
}

public class ParamiteraiseMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		test3 t1=new test3();
		Scanner sc=new Scanner(System.in);
		int a,b;
		System.out.println("Enter two number ");
		a=sc.nextInt();
		b=sc.nextInt();
		t1.sub(a,b);
		t1.mul(a,b);
		t1.div(a,b);

	}

}
