package One;

public class SecondWayOfPrime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Prime Numbers are ");
		for(int j=2;j<=100;j++) {
		int cnt=0;
		for(int i=2;i<j;i++) {
			if(j%i==0) {
				cnt++;
			}
		}
		if (cnt==0) {
			System.out.println(j);
		}
		
		}

	}

}
