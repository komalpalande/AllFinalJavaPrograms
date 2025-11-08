package One;

public class Fiboacci {

	public static void main(String[] args) {
		int n1=0;
		int n2=1;
		System.out.print(n1+" "+n2+" ");
		for(int i=1;i<=5;i++) //1<=5 2<=2 3<=5 4<=5 5<=5 6<=5f
		{
			int n3=n1+n2;
			System.out.print(n3+" ");//1 2 3 5 8
			n1=n2;//n2=1 1 2 3 5
			n2=n3;//n2=1 2 3 5 8
			
		}
		
		

	}

}
