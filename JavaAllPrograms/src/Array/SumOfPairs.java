package Array;

public class SumOfPairs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,2,3,4};
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				for(int k=j+1;k<a.length;k++) {
					int sum=a[i]+a[j]+a[k];
					System.out.println(a[i]+" "+a[j]+" "+a[k]+" Manually Sum = "+(a[i]+a[j]+a[k])+" sum through variable "+sum);
				}
			}
		}

	}

}
