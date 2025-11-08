package May2025;

public class Pattern19 {

	public static void main(String[] args) {
		for (int i = 1; i <= 5; i++) {
			for (int j = 4; j >= i; j--) {
				System.out.print(" ");
			}
			for (int k = 1; k <= 5; k++) {
				System.out.print("*");
			}
			System.out.println();
		}
		for (int i = 2; i <= 5; i++) {
			for (int j = 2; j <= i; j++) {
				System.out.print(" ");
			}
			for (int k = 1; k <= 5; k++) {
				System.out.print("*");
			}
			System.out.println();
		}

	}

}
