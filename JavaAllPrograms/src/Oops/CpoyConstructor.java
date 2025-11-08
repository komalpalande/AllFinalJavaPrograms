package Oops; 
class test6{
	int a1;
	String b1;
	test6(int id, String name){
		a1=id;
		b1=name;
	}
	test6 (test6 t){
		a1=t.a1;
		b1=t.b1;
		
	}
	void abc() {
		System.out.println(a1+" "+b1);
	}
}

public class CpoyConstructor {

	public static void main(String[] args) {
		test6 t1=new test6(2,"ABC");
		t1.abc();
		test6 t2=new test6(t1);
		t2.abc();
		
		
	}

}
