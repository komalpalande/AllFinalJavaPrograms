package Oops;

class Abc1 {
//	void fact() {
//		int n=5;
//		int fact=1;
//		
//		for(int i=1;i<=n;i++) {
//			fact = fact*i;
//			
//		}
//		System.out.println("Fact = "+fact);
//	}
	void sum() {
	int n=382;
	int rem;
	int sum=0;
	while(n>0){
		rem = n%10;
		sum=sum+rem;
		n=n/10;
		
	}
	System.out.println(sum);
	}
}

public class Fact {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Abc1 obj = new Abc1();
		obj.sum();

	}

}













