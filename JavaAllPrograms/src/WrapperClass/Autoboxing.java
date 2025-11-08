package WrapperClass;

public class Autoboxing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10;
		float b=10.5f;
		int c=100;
		boolean d=true;
		
		Integer aobj=Integer.valueOf(a);
		Float bobj=Float.valueOf(b);
		Long cobj=Long.valueOf(c);
		Boolean dobj=Boolean.valueOf(d);

		
		//instanceof =>it is used to check object is of primitive data types is correct or not
		if (aobj instanceof Integer) {
			System.out.println("aobj is object of Integer");
		}
		if(bobj instanceof Float) {
			System.out.println("bobj is object of Float");
		}
		if (cobj instanceof Long) {
			System.out.println("cobj is object of Long");
		}
		if (dobj instanceof Boolean) {
			System.out.println("dobj is object of Boolean");}
	}

}
