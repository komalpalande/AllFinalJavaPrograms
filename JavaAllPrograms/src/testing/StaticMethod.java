package testing;
class static1{
	static String schoolname="SPP";
	String studname;
	static1(String nm) {
		this.studname=nm;//constructor for assining the value to the variable
		
	}
	public void show() {
		System.out.println(studname+" learn in "+schoolname);
	}
}
public class StaticMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		static1 a1=new static1("Komal");
		a1.show();
		static1 a2=new static1("Kranti");
		a2.show();

	}

}
