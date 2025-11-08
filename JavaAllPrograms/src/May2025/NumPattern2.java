package May2025;

public class NumPattern2 {

	public static void main(String[] args) {
		for(int i=1;i<=5;i++) {
			//i=1 i<=5
			//i=2 i<=5
			//i=3 i<=5
			//i=4 i<=5
			//i=5 i<=5
			//i=6 i<=5 F
			for(int j=1;j<=i;j++) {
				//j=1;j<=i                                     Print=   1
				//j=1;j<=2 j=2;j<=2                            print=   2 2
				//j=1;j<=3 j=2;j<=3 j=3;j<=3                   print=   3 3 3
				//j=1;j<=4 j=2;j<=4 j=3;j<=4 j=4;j<=4          Print=   4 4 4 4
				//j=1;j<=5 j=2;j<=5 j=3;j<=5 j=4;j<=5 j=5;j<=5 Print=   5 5 5 5 5
				
				System.out.print(i+" ");
			}
			System.out.println();
		}

	}

}
