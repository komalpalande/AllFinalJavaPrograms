package Array;

public class PrintOnlyInnerElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][]= {{1,2,3,4},
				{1,3,5,6},
				{5,6,6,8},
				{8,9,0,1}
		};
		int sum=0;
		float avg=0;
		for(int i=1;i<a.length-1;i++) {
			for(int j=1;j<a.length-1;j++) {
				System.out.print(a[i][j]+" ");
				sum=sum+a[i][j];
			}
			System.out.println();
		}
		System.out.println("Sum of element: "+sum);
		avg=sum/a.length;
		System.out.println("Average is: "+avg);

	}

}
