package May2025;

public class NumPattern1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stu4
		for(int i=1;i<=5;i++) {
			//i=1 i<=5
			//i=2 i<=5
			//i=3 i<=5
			//i=4 i<=5
			//i=5 i<=5
			//i=6 i<=5 F
			for(int j=1;j<=i;j++) {
				//j=1;j<=i                                     1
				//j=1;j<=2 j=2;j<=2                            1 2
				//j=1;j<=3 j=2;j<=3 j=3;j<=3                   1 2 3
				//j=1;j<=4 j=2;j<=4 j=3;j<=4 j=4;j<=4          1 2 3 4
				//j=1;j<=5 j=2;j<=5 j=3;j<=5 j=4;j<=5 j=5;j<=5 1 2 3 4 5
				
				System.out.print(j+" ");
			}
			System.out.println();
		}

	}

}
