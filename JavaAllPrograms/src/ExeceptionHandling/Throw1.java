package ExeceptionHandling;

public class Throw1 {

	public static void main(String[] args) {
		int num=-5;
		if(num>0) {
			System.out.println("Number is positive");
			}
			else {
				throw new ArithmeticException("negative number");
			}
		}

	}


