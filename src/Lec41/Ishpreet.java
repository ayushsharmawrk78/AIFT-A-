package Lec41;

public class Ishpreet {

	
	
	public void payment(String text) {
		System.out.println("pay");
		
		if(text=="UPI") {
			System.out.print("done through");
		}else if (text=="NEFT") {
			System.out.print("done through NEFT");
		}
	}
}
