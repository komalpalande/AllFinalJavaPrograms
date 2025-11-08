package Array;

public class EvenOddPrintingWithIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {1,2,3,4,5,6};
		int b[]=new int[a.length];
		int index=0;
		for(int i=0;i<a.length;i++) {//0<6 //1<6 2<6  3<6  4<6 5<6 6<6F
			if(a[i]%2==0) {//1%2==0F 2%2==0T 3%2==0F 4%2==0T 5%2==0F 6%2==0T
				b[index]=a[i];//b[0]=a[1] //b[1]=a[3] //b[2]=a[5] 
				index++;//1 2
			}
		}
		for(int i=0;i<a.length;i++) { //0<6 //1<6 2<6  3<6  4<6 5<6 6<6F
			if(a[i]%2!=0) {//1%2!=0T 2%2!=0F 3%2!=0T 4%2!=0F 5%2!=0T 6%2!=0F
				b[index]=a[i];//b[3]=a[0] //b[4]=a[2] //b[5]=a[4] 
				index++;//4 5
			}
		}
		for(int i=0;i<b.length;i++) {//0<6 //1<6 2<6  3<6  4<6 5<6 6<6F
			System.out.println(b[i]+" index= "+i);
//			        2 index= 0
//					4 index= 1
//					6 index= 2
//					1 index= 3
//					3 index= 4
//					5 index= 5

		}

	}

}
