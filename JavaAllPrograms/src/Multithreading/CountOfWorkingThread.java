package Multithreading;
class test2 extends Thread{
	public void run() {
		
		//it is use to find the count of current active threads
		System.out.println(Thread.currentThread().activeCount());
	}
}

public class CountOfWorkingThread {

	public static void main(String[] args) {
		test2 t1 = new test2();
		t1.start();
		test2 t2 = new test2();
		t2.start();
		test2 t3 = new test2();
		t3.start();
		
	}

}
