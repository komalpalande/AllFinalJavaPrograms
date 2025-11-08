package Multithreading;
class test13 extends Thread{
 public void run() {
	 System.out.println(Thread.currentThread().getName());
 }
}

public class ChangeNameofThread {

	public static void main(String[] args) {
		
		test13 tt=new test13();
		tt.setName("First");
		tt.start();
		
	}

}
