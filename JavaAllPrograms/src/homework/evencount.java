package homework;

public class evencount {

	public static void main(String[] args) {
		int cnt=0;
		for(int i=1;i<=100;i++) {
			if(i%2==0) {
				cnt++;
				System.out.println(i);
			}
			}
		System.out.println("count is "+cnt);
	}

}
