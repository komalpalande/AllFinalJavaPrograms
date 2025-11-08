package Multithreading;
class test8 extends Thread{
	public void run() {
		for(int i=0;i<=2;i++) {
			System.out.println(Thread.currentThread().getState());
		}
	}
}
public class GetState {

	public static void main(String[] args) {
		test8 t=new test8();
		t.start();
		

	}

}
