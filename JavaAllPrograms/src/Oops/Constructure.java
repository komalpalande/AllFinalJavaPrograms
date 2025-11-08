package Oops;
class Abc{
	Abc(float b){
		System.out.println("Hello");
	}
	Abc(int a,String name){
		System.out.println(a+" "+name);
	}
}

public class Constructure {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Abc a = new Abc(1,"Rajashri");
Abc b = new Abc(1.4f);
	}

}
