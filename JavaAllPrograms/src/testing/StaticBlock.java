package testing;

class trainer{
	static String name;
	static int No=1;
	
	static {//static block is used to initilize the value to the static variable
		//it call automatically it use behalf of the constractor because constuctor
		//need to call using object and static method not use object so we use static block
		
		//it call before main method
	name="Om";
	}
	public static void showinfo() {
		System.out.println("Name of Trainer is "+name+" and number is "+No);
	}
}

public class StaticBlock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		trainer.showinfo();

	}

}
