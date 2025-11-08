package Inheritance;

 class One{
	void ab() {
		System.out.println("Base Class");
	}
 }
 class Two extends One{
	 void cd() {
		 System.out.println("Derived Class 1");
	 }
	 
 }
 class Three extends One{
	 void ef() {
		 System.out.println("Derived class 2");
	 }
	 
 }

public class HierachicalInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Two t1=new Two();
		Three t2=new Three();
		t1.ab();
		t1.cd();
		t2.ab();
		t2.ef();
//		t2.cd();
//		t1.ef();

	}

}
