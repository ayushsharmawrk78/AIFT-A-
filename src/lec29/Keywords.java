package lec29;

public class Keywords {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		Runnable task = () -> {
			Obj.incrementer();
		};
		
		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);
		
		t1.start();
	
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println(Obj.count);
		
	}

	
}

class Obj {
	
	static int count =0;
	
	
	public synchronized static void incrementer () {
		for (int i = 0; i < 10000; i++) {
			count++;
		}
	}
	
}
