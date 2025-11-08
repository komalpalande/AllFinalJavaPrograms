package Array;

public class CopyArray {

	public static void main(String[] args) {
		int a[]= {1,2,3,4};
		int b[]=new int[a.length];
		for(int i=0;i<b.length;i++) {
//			b[i]=a[i];          //print normal element
			b[i]=a[i]*a[i];     //print square of element
			//System.out.println(b[i]);
		}for(int i=0;i<b.length;i++) {
			System.out.println(b[i]);
		}
		
		

	}

}
