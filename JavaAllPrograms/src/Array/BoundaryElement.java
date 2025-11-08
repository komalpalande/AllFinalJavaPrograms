package Array;

public class BoundaryElement {

	public static void main(String[] args) {
		int a[][]= {
				{1,2,3},
				{4,5,6},
				{1,2,3}
		};
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length;j++) {
				if (i == 0 || j ==0  ) {
					System.out.print(a[i][j]);
				}
			if (i==a.length-1&&j==a.length){
					System.out.print(" ");
				}
				
			}
			System.out.println();
		}

	}

}
