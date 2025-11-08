package Oops;

import java.util.Scanner;

class test0 {
	int id;
	String name;
}
//class test1 {
//	int sid;
//}

public class Object {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		test0 t1 = new test0();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a value");
		int a = t1.id = sc.nextInt();
		String b = t1.name = sc.next();
		
		test0 t2 = new test0();
		int c = t2.id = sc.nextInt();
		String d = t2.name = sc.next();
		
		test0 t3 = new test0();
		int e = t3.id = sc.nextInt();
		String f = t3.name = sc.next();
		System.out.println(a + " " + b);
		System.out.println(c + " " + d);
		System.out.println(e + " " + f);
//		test1 tt = new test1();
//		tt.sid = 10;
//		System.out.println(tt.sid);
	}

}
