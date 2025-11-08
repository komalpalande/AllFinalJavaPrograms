package Oops;
class test7{
	int id;
	String name;
	test7(int id,String name){
	this.name=name;
	this.id=id;
	}
	void show() {
		System.out.println(id);
		System.out.println(name);
	}
}

public class this_keyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		test7 t1 = new test7(1,"Rajee");
		t1.show();
		

	}

}
