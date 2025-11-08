package Array;

public class SumOf3D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][][] = { { { 1, 5, 3 },//    [][][] ==>[number of 2D array][row][column]
            { 4, 2, 3 },
            { 3, 2, 8 } },
	
{ { 1, 2, 5 },
{ 4, 5, 3 }, 
{ 1, 8, 3 } }

};
		int sum=0;
	for(int i=0;i<a.length;i++) {
		for(int j=0;j<a[i].length;j++) {
			for(int k=0;k<a[i][j].length;k++) {
				sum+=a[i][j][k];
			}
		}
	}
	System.out.println(sum);

	}

}
