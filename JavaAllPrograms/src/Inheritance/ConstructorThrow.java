package Inheritance;
class test0{
	test0(){
		System.out.println("show");
	}
	
}
class test2 extends test0 {
	test2()
	{
		System.out.println("get");
	}
	
}

public class ConstructorThrow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		test2 t1=new test2();

	}

}
