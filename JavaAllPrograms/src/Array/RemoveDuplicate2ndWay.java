package Array;

public class RemoveDuplicate2ndWay {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]={1,2,3,4,1,2};
		for(int i=0;i<a.length;i++) {//
			//i=0 0<6
			//i=1 1<6
			//i=2 2<6
			//i=3 3<6
			//i=4 4<6
			//i=5 5<6
			int cnt=0;
			
			for(int j=0;j<i;j++) {
				//i=0  j=0<i-f j<if
				//j=0 j<i 
				//j=0 j=1 //j=1<i=2
				//j=0 j=1 j=2  //j=2<i=3
				//j=0 j=1 j=2 j=3   //j=3<i=4 
				//j=0 j=1 j=2 j=3 j=4    //j=4<i=5

				if(a[i]==a[j]) {
					
					//2==1f
					//3==1f //3==2f
					//4==1f //4==2f 4==3f
					//1==1t //1==2f 1==3f 1==4f
					//2==1f //2==2t 2==3f 2==4f 2==1f
					
					cnt++;
					//i=1 cnt=0
					//i=2 cnt=0
					//i=3 cnt=0
					//i=4 cnt=0
					//i=1 cnt =1
					//i=2 cnt=1
				}
			}
			if(cnt==0) {//1 2 3 4
				System.out.println(a[i]);
			}
			
		}

	}

}
