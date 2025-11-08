package Array;

public class Calculator {
	public static void main(String[] args) {
		int a1[][] = { { 10, 14, 18 }, { 4, 7, 6 } };
		int a2[][] = { { 5, 7, 9, 8 }, { 1, 1, 1, 9 } };
		int Add[][] = new int[3][4];
		int sub[][] = new int[2][3];
		int mult[][] = new int[2][3];
		int div[][] = new int[2][3];
		System.out.println("Addition:=  ");
		for (int i = 0; i < a1.length; i++) {
			for (int j = 0; j < a1[i].length; j++) {
				Add[i][j] = a1[i][j] + a2[i][j];
				System.out.print(Add[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println("Subtraction:=  ");
		for (int i = 0; i < a1.length; i++) {
			for (int j = 0; j < a1[i].length; j++) {
				sub[i][j] = a1[i][j] - a2[i][j];
				System.out.print(sub[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println("Addition:=  ");
		for (int i = 0; i < a1.length; i++) {
			for (int j = 0; j < a1[i].length; j++) {
				mult[i][j] = a1[i][j] * a2[i][j];
				System.out.print(mult[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println("division:=  ");
		for (int i = 0; i < a1.length; i++) {
			for (int j = 0; j < a1[i].length; j++) {
				div[i][j] = a1[i][j] / a2[i][j];
				System.out.print(div[i][j]+" ");

			}
			System.out.println();
		}

	}

}
