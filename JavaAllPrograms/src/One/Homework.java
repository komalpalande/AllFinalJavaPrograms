package One;

public class Homework {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1to 100
		// sum of even
		//sum of odd
	int sum=0;
	int sum2=0;
	
		for(int i=1;i<=100;i++) {
			if(i%2==0) {
				sum=sum+i;
				
			}
			else
				sum2=sum2+1;
		}
		
		System.out.println ("even = "+sum);
		System.out.println ("odd = "+sum2);
	}

}
