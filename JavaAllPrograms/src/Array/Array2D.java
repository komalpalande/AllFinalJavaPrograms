package Array;

public class Array2D {

	public static void main(String[] args) {

		int a[][] = { { 12, 34, 45 }, { 56, 67, 78 }
		};
		
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				System.out.print(a[i][j] + " ");
			}

			System.out.println();
		}

	}

}
