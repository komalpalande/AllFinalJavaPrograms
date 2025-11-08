package ExeceptionHandling;

public class ExceptionDemo2 {

	public static void main(String[] args) {
		int a=01,b=0;
		try {
		if(b==0) {
			throw new ArithmeticException("/ by zero");
		}
		else {
			System.out.println(a/b);
		}
//		}catch(ArithmeticException e) {
//			
//			
//			System.out.println("Hello");
//		}
		}finally{
		System.out.println("Hello");
	}
	}
}
