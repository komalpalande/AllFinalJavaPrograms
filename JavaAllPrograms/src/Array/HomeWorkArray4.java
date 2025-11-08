package Array;

public class HomeWorkArray4 {

	public static void main(String[] args) {
		//calculate and print the sum of each column in a 2D array.
		
		int a[][]= {{1,2,3},{4,5,6},{7,8,9}};
		int sum=0;
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				sum+=a[i][j];
				//System.out.print(a[i][j]);
			}
			System.out.println(sum);
		}
	}

}
