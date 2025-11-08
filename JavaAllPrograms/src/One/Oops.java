package One;
class one{// class
	int a;//varialbe // field
	String address;
	String name;
}

public class Oops {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		one o1=new one();// class obj_refrence= new(keyword) default constructor
		o1.a=10;
		o1.name="abc";
		o1.address="Mukahi";
		System.out.println(o1.a+" "+o1.name+" "+o1.address);

	}

}
