package May2025;

public class CharPattern8 {

	public static void main(String[] args) {
		int n = 5; // Height of half the diamond

		// Upper half
		for (int i = 1; i <= n; i++) {
			// Print leading spaces
			for (int s = 1; s <= n - i; s++) {
				System.out.print(" ");
			}

			// Print increasing characters from 'A'
			for (int j = 1; j <= i; j++) {
				System.out.print((char) ('A' + j - 1));
			}

			// Print decreasing characters
			for (int j = i - 1; j >= 1; j--) {
				System.out.print((char) ('A' + j - 1));
			}

			System.out.println();
		}

		// Lower half
		for (int i = n - 1; i >= 1; i--) {
			// Print leading spaces
			for (int s = 1; s <= n - i; s++) {
				System.out.print(" ");
			}

			// Print increasing characters from 'A'
			for (int j = 1; j <= i; j++) {
				System.out.print((char) ('A' + j - 1));
			}

			// Print decreasing characters
			for (int j = i - 1; j >= 1; j--) {
				System.out.print((char) ('A' + j - 1));
			}

			System.out.println();
		}
	}
}
