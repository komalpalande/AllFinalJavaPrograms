package May2025;

public class Pattern20 {

	public static void main(String[] args) {
//		plus sign using star pattern
		// int n=5;
		for (int i = 1; i <= 5; i++) {
			for (int j = 1; j <= 5; j++) {
				if (i == 3 || j == 3) {
					System.out.print("*");
				} else {
					System.out.print("0");
				}
			}
			System.out.println();

		}
	}
}
