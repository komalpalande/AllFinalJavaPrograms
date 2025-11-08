package Array;

public class Array__3D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = { 1, 2, 3 };//         []=row or length
		int b[][] = { { 1, 2, 3 }, { 1, 2, 3 }, { 1, 2, 3 } };//[][]	=>[row][column]
		int c[][][] = { { { 1, 100, 3 },//    [][][] ==>[number of 2D array][row][column]
			              { 1, 2, 3 },
			              { 1, 2, 500 } },
				
		  { { 1, 2, 3 },
			{ 1, 50, 3 }, 
			{ 1, 20, 3 } }

		};
//		System.out.println(c[0][0][1]);
//		System.out.println(c[0][2][2]);
//		System.out.println(c[1][1][1]);
//		System.out.println(c[1][2][1]);
		
		int sum=0;
		for(int i=0;i<c.length;i++) {
			for(int j=0;j<c[i].length;j++) {
				for(int k=0;k<c[i][j].length;k++) {
					System.out.print(c[i][j][k]+" ");
					sum+=c[i][j][k];
				}
				System.out.println();
			}
			System.out.println();

		}
		
		System.out.println("Sum = "+sum);
		

	}

}
