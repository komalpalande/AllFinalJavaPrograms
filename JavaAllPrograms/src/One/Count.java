package One;

public class Count {

	public static void main(String[] args) {
		int count = 0;
		System.out.print("even Numbers are: ");
		for(int i=1;i<=10;i++) {
			if(i%2==0) {
				System.out.print(i+" ");
			count++;
		}
		}
		System.out.println();
		System.out.println("count of Even number is: "+count);
	}

}
