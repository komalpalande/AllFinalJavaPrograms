package Array;

public class SkipInnerElement {

	public static void main(String[] args) {
		int a[][] = { { 1, 2, 3, 4 }, { 1, 3, 5, 6 }, { 5, 6, 6, 8 }, { 8, 9, 0, 1 } };
		int sum=0;
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a.length; j++) {
				if (i == 0 || i == a.length - 1 || j == 0 || j == a.length - 1) {

					System.out.print(a[i][j]);
					sum=sum+a[i][j];

				} else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println("Sum is: "+sum);
		System.out.println("Average is: "+sum/a.length);

	}

}
