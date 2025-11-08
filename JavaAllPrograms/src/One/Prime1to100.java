package One;

public class Prime1to100 {

	public static void main(String[] args) {
		System.out.println("Prime numbers are:");
		for (int j = 1; j <= 100; j++) {
			int cnt = 0;
			for (int i = 1; i <= j; i++) {
				if (j % i == 0) {
					cnt++;
				}
				
			}
				if (cnt == 2) {
					System.out.println(j);
				}
			

		}
	}

}
