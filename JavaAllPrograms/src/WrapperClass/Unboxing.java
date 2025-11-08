package WrapperClass;

public class Unboxing {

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
		
		int a1=aobj.intValue();
		float b1=bobj.floatValue();
		long c1=cobj.longValue();
		boolean d1=dobj.booleanValue();
		
		System.out.println("value of a1= "+a1);
		}

}
