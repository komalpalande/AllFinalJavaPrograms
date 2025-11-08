package ExeceptionHandling;
//Exception demo By Using User define class
class ErrorDemo extends Exception {
	ErrorDemo(String s) {
		System.err.println(s);
	}
}

public class Exceptiondemo1 {

	public static void main(String[] args) throws ErrorDemo {
		int a=10,b=0;
		
	try {
	if(b==0) {
		throw new ErrorDemo(" / by zero");
	}
	else {
		System.out.println(a/b);
	}
	}finally {
		System.out.println("Hello");
	}
}
}