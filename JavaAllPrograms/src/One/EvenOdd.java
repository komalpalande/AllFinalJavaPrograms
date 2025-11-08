package One;

public class EvenOdd {

	public static void main(String[] args) {
		System.out.println("Even Numbers are: ");
		for(int i=1;i<=100;i++) {
			if(i%2==0) {
				
				System.out.print(" "+i);
			}
		}
		System.out.println();
		System.out.println("odd Numbers are: ");
		for(int i=1;i<=100;i++) {
			if(i%2==1) {
				
				System.out.print(" "+i);
			}
		}

	}

}
