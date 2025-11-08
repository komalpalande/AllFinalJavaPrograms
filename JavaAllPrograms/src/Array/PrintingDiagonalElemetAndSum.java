package Array;

public class PrintingDiagonalElemetAndSum {

	public static void main(String[] args) {
		int a[][] = { { 1, 2, 3, 4 }, { 1, 5, 5, 6 }, { 5, 6, 6, 8 }, { 8, 9, 0, 3 } };
		int sum = 0;
		float avg = 0;
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {
				if (i == j)//    a[i]==a[j] both are equals 
					{
					System.out.print(a[i][j]);
					sum = sum + a[i][j];
				} else {
					System.out.print(" ");
				}

			}
			System.out.println();
		}
		System.out.println("Sum is: " + sum);
		System.out.println("Average is: " + sum / a.length);

	}

}
