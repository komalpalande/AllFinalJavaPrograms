package Array;

public class EvenOdd {

	public static void main(String[] args) {
int a[][]= {{1,2,3,4},{5,6,7,8}};
for(int i=0;i<a.length;i++) {
	for(int j=0;j<a[i].length;j++) {
		if(a[i][j]%2==0) {
			System.out.println("Even "+a[i][j]);
		}
		else {
			System.out.println("Odd "+a[i][j]);
		}
	}
}
	}

}
