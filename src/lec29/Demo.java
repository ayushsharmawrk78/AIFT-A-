package lec29;

public class Demo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

//		
//		Runnable task = () -> {
//			
//			for (int i = 0; i < 10; i++) {
//				System.out.println(i);
//			}
//		};
//		Thread a = new Thread(task);
//	}
		
		//System.out.println(1);

//		Thread.sleep(10000);

//		for (int i = 0; i < 10; i++) {
//			System.out.println(i+ Thread.currentThread().getName());
//		}
System.out.println("hello");
		Mythread t2 =new Mythread();
		t2.start();
		t2.join();
	
		
		for (int i = 0; i <10; i++) {
			System.out.println(i+ Thread.currentThread().getName());
		}
		


		

}
}
class Mythread extends Thread{
	
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
		for (int i = 0; i < 10; i++) {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			System.out.println(i+ Thread.currentThread().getName());
		}
	}
}
