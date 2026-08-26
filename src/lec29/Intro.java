package lec29;

public class Intro {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
Type t1 = new Type();

t1.start();
Thread.sleep(1000);

Type.flag=false;
System.out.println(Type.flag+"HELLLOOOO");
	}

}

class Type extends Thread{
	static volatile boolean flag  = true;
	
	
	public static void fun() {
		System.out.println("looop started");
		
		while(flag==true) {
			
		}
		
		System.out.println(flag);
		System.out.println("flag become false");
	}
	
	@Override
	public void run() {
		// TODO Auto-generated method stub
fun();
	}
}
