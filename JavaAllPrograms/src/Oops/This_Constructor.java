package Oops;
class test9{
	test9(){
		this(1);
		System.out.println("Constuctor1");
	}
	test9(int n){
		System.out.println("Constuctor2");
	}

    test9(int n,int m){
    	this();
    	
    	System.out.println("Constructor3");
    }
}

public class This_Constructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
test9 t1= new test9(1,2);
	}

}
