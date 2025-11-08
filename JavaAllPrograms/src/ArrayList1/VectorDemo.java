package ArrayList1;

import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) {
		Vector<Double> salary=new Vector();
		salary.add(100000.00);
		salary.addElement(20000.00);
		System.out.println(salary);
		
		System.out.println(salary.get(0));
		
		
		salary.set(0, 150000.40);
		System.out.println(salary);
		
		
		Vector<Double> id=new Vector();
		id.add(1.1);
		id.add(2.1);
		
		salary.addAll(id);
		System.out.println(salary);
		
		
		salary.remove(3);
		System.out.println(salary);
		
		salary.add(1.1);
		salary.add(11.1);
		
		
		salary.removeAll(id);

	}

}
