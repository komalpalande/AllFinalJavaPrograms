package Multithreading;

class thread1 implements Runnable{
public void run() {
	System.out.println("Run");
}
}

public class secondWayofCreatingThread {

	public static void main(String[] args) {
		thread1 th=new thread1();
		Thread tt=new Thread(th);//Create object of Thread Class which is predefine
		                         //create object for start method
		tt.start();
		

	}

}
