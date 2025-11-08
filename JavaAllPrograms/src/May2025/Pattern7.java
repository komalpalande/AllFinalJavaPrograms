package May2025;

public class Pattern7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=5;i++) {
			//i=1 i<=5
			//i=2 i<=5
			//i=3 i<=5
			//i=4 i<=5
			//i=5 i<=5
			for(int j=2;j<=i;j++ ) {
				//j=2 j<=1F
				//j=2 j<=2                                    " "
				//j=2 j<=3 //j=3 j<=3                         " "," "
				//j=2 j<=4 //j=3 j<=4 //j=4 j<=4              " "," "," "
				//j=2 j<=5 //j=3 j<=5 //j=4 j<=5 //j=5 j<=5   " "," "," "," "
				System.out.print(" ");
			}
			for(int k=5;k>=i;k--) {
				//k=5 k>=1 //k=4 k>=1 //k=3 k>=1 //k=2 k>=1 //k= k>=1   *****
				//k=5 k>=2 //k=4 k>=2 //k=3 k>=2 //k=2 k>=2
				//k=5 k>=3 //k=4 k>=3 //k=3 k>=3 
				//k=5 k>=4 //k=4 k>=4 
				//k=5 k>=5
				System.out.print("*");
			}
			System.out.println();
		}

	}

}
