package testing;
class student{
	private String name1="RajashreeBai";
	private String name2="NikiiBai";

	public void display() {
		System.out.println("Name of Students are "+name1+" "+name2);
	}
}
public class Demo2 {

	public static void main(String[] args) {
		student n=new student();
		n.display();
	}

}
