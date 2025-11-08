package Array;

public class TranposeArray {

	public static void main(String[] args) {
		int a[][]= {{1,2,4},{5,6,7},{5,6,8}};
		int max=0;
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				System.out.print(a[i][j]+" ");
			
			}
			System.out.println();}
		
			System.out.println();
			System.out.println("Transpose of array");
	
		int col=a[0].length;
		int row=a.length;
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				System.out.print(a[i][j]+" ");
			
			}
			System.out.println();
	}
		
	}
}
