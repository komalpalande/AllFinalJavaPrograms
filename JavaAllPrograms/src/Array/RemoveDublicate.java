package Array;

public class RemoveDublicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[]= {1,2,3,4,3,4};
		System.out.println(a.length);
		for(int i=0;i<a.length;i++)//0<6 1<6 2<6 3<6 4<5 5<6  6<6F
		{
			//i=1 2 3 4 3 4
			int cnt=0;
			for(int j=i+1;j<a.length;j++)
			{
				//i=1 //j=2 3 4 3 4   1<6 2<6 3<6 4<5 5<6  6<6F
				//i=2 //j=3 4 3 4   2<6 3<6 4<5 5<6  6<6F
				//i=3 //j=4 3 4   3<6 4<5 5<6  6<6F
				//i=4 //j=3 4    4<5 5<6  6<6F
				//i=3 //j=4      5<6  6<6F
				//i=4 6<6F
				if(a[i]==a[j]) {
					//1!=2  1!=3 1!=4 1!=3 1!=4 
					//2!=3 2!=4 2!=4
					//3!=4 3==3 3!=4
					//4!=3 4==4
					//3!=4
					//4
					cnt++;
					//i=1 cnt = 0
					// i=2 cnt=0
					//i=3 cnt=1/
					//i=4 cnt = 1
					//i=3 cnt=0
					//i=4 cnt =0
					
				}
					
			}
			if(cnt==0) {
				//1 2 3 4
				System.out.println(a[i]+" index position is:= "+i);
			}
		}
		

	}

}
