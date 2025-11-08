package testing;

class Student12{
	private String name;
	private int rollno;
	private float marks;
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	public float getMarks() {
		return marks;
	}
	public void setMarks(float marks) {
		this.marks = marks;
	}
	
}

public class GetterAndSetter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student12 s=new Student12();
		s.setName("Rajashree");
		s.setRollno(10);
		s.setMarks(90.20f);
		System.out.println("Name is "+s.getName()+"rollno is"+s.getRollno()+"marks are"+s.getMarks());

	}

}
