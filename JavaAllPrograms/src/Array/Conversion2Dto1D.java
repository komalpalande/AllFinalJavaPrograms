package Array;

public class Conversion2Dto1D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][]= {{1,2,3},{4,5,6},{7,8,9}};
//		int row=3;
//		int col=3;
		int b[]=new int[a.length*a[0].length];
		int index=0;
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length;j++) {
				b[index++]=a[i][j];
				
			}
		}
		for(int i=0;i<b.length;i++) {
			System.out.print(b[i]+", ");
		}
		
	}

}
