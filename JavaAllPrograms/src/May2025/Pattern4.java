package May2025;

public class Pattern4 {

	public static void main(String[] args) {
		for(int i=1;i<=5;i++) {
			//i=1 i<=5
			//i=2 i<=5
			//i=3 i<=5
			//i=4 i<=5
			//i=5 i<=5
			for(int j=1;j<=i;j++) {
				//j=1 j<=i=1                                            *
				//j=1 j<=2;; j=2 j<=i                                   * *
				//j=1 j<=2;; j=2 j<=i;; j=3j<=i                         * * *
				//j=1 j<=2;; j=2 j<=i;; j=4j<=i;; j=4 j<=i              * * * *
				//j=1 j<=2;; j=2 j<=i;; j=3j<=i;; j=4 j<=i;; j=5 j<=i   * * * * *
				System.out.print("* ");
			}
			System.out.println();
		}
		for(int i=1;i<=5;i++) { 
			//i=1 i<=5
			//i=2 i<=5
			//i=3 i<=5
			//i=4 i<=5
			//i=5 i<=5
			for(int j=4;j>=i;j--) {
				//j=5 j>=i;; j=4 j>=i;; j=3 j>=i;; j=2 j>=i;;           * * * * 
				//j=5 j>=i;; j=4 j>=i;; j=3 j>=i;;                      * * * 
				//j=5 j>=i;; j=4 j>=i;;                                 * *
				//j=5 j>=i;;                                            *
				System.out.print("* ");
			}
			System.out.println();
		}
		
		
	}

}
