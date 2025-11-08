package Multithreading;
class test7 extends Thread{
	public void run() {
		for(int i=0;i<=2;i++) {
			System.out.println(Thread.currentThread().getName());
		}
	}
}

public class VariousStopMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		test7 t=new test7();
		t.start();
		t.suspend();//use to suspend thread
		t.resume();//use to resume those threads 
//		             which are suspended
		t.stop();//use to stop current thread
		test7 tt=new test7();
		tt.start();

	}

}
