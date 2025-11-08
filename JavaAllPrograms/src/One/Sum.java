package One;

public class Sum {

	public static void main(String[] args) {
		int sum=0;//1 3 6 10 15 21 28 36 45 55
		for(int i=1;i<=10;i++) {
			//i<=10 2<=10 3<=10 4<=10 5<=10 6<=10 7<=10 8<=10 9<=10 10<=10
			sum=sum+i;
			//sum=0+1=1
			//sum=1+2=3
			//sum=3+3=6
			//sum=6+4=10
			//sum=10+5=15
			//sum=15+5=21
			//sum=21+7=28
			//sum=28+8=36
			//sum=36+9=45
			//sum=45+10=55
		}
		System.out.println(sum);
	}

}
