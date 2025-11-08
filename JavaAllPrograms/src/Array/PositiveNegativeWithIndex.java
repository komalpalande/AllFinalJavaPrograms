package Array;

public class PositiveNegativeWithIndex {

	public static void main(String[] args) {
		int a[]= {-3,-2,-1,1,2,3};
		int b[]=new int[a.length];
		int index=0;
		
		
		for(int i=0;i<a.length;i++) {//0<6 //1<6 2<6  3<6  4<6 5<6 6<6F
			if(a[i]<0) {//-3>0t -2>0t -1>0t 1>0f 2>0f 3>0f
				b[index]=a[i];// b[0]=1 b[1]=2 b[2]=3
				index++;//4 5 6
			}
		}
		for(int i=0;i<a.length;i++) {//0<6 //1<6 2<6  3<6  4<6 5<6 6<6F
			if(a[i]>0) {//-3>0F -2>0f -1>0f 1>0t 2>0t 3>0t
				b[index]=a[i];// b[3]=-1 b[4]=-2 b[5]=-3
				index++;//4 5 6//1 2 3
			}
		}
		
		for(int i=0;i<b.length;i++) {//0<6 //1<6 2<6  3<6  4<6 5<6 6<6F
			System.out.println(b[i]+" "+i);
//			-3 0
//			-2 1
//			-1 2
//			1 3
//			2 4
//			3 5
		}

	}

}
