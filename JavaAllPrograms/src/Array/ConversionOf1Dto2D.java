package Array;

public class ConversionOf1Dto2D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = { 1, 2, 3, 4, 5, 6, 8, 7, 9 };
		int row = 3;
		int col = 3;
		int b[][] = new int[row][col];
		int index = 0;
		for (int i = 0; i < row; i++) {

			for (int j = 0; j < col; j++) {
				b[i][j] = a[index++];
			}
		}
		for (int i = 0; i < row; i++) {

			for (int j = 0; j < col; j++) {
				System.out.print(b[i][j] + " ");
			}
			System.out.println();
		}

	}

}
