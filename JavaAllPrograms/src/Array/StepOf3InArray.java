package Array;

public class StepOf3InArray {

	public static void main(String[] args) {
		int a[]= {1,3,5,7,8,9};
		int k=3;
		for(int i=0;i<a.length-k+1;i++) {
			int sum=0;
			for(int j=i;j<i+k;j++) {
				System.out.print(a[j]+" ");
				sum=sum+a[j];
			}
			System.out.println(" Sum is = "+sum);
			System.out.println();
		}

	}

}
