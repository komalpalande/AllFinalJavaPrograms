package Array;

public class AdditionOfArray {

	public static void main(String[] args) {
		int a1[][]= {{11,3,3},{4,7,6}};
		int a2[][]= {{5,7,9},{9,4,5}};
		int a3[][]= {{1,2,3},{1,2,3}};
		int Add[][]=new int[2][3];
		
		
				
		for(int i=0;i<a1.length;i++) {
			for(int j=0;j<a1[i].length;j++) {
				Add[i][j]=a1[i][j]+a2[i][j]+a3[i][j];
				System.out.print(Add[i][j]+"| ");
				
			}
			System.out.println();
		}

	}

}
