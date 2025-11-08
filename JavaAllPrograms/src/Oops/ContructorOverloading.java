package Oops;
class abc1{
	abc1(){
		System.out.println("Hello");
	}
	abc1(int n){
		System.out.println(n);
	}
	abc1(float b){
		System.out.println(b);
	}
	
}

public class ContructorOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		abc1 a1=new abc1();
		abc1 a2=new abc1(12);
		abc1 a3=new abc1(1.2f);

	}

}
