package Multithreading;
class test9 extends Thread{
	public void run() {
		for (int i = 1; i < 3; i++) {
			//use to check that the given thread is daemon thread or not
			System.out.println(Thread.currentThread().isDaemon());
			
		}
	}
}

public class DaemonThread {
//garbage collector - daemon thread
	public static void main(String[] args) {
		test9 t=new test9();
		t.setDaemon(true);//used to set as daemon thread
		t.start();
		test9 tt=new test9();
		tt.start();
		
		

	}

}
