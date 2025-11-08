package One;

public class PositiveNegative {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=12345;
		int sum=0;
		int rem;
		int sum1=0;
		while(num<0  ||  num>0) {
			rem=num%10;
			num=num/10;

			if(rem<0) {

				sum=sum+rem;
			}
			else {
				sum1=sum1+rem;
			}
		}

		System.out.println("Sum of negative number: "+sum);
		System.out.println("Sum of Positive number: "+sum1);

	}

}
