package Lec41;

public interface Hardik {

	
	
	void pay();
}

class UPI implements Hardik{

	@Override
	public void pay() {
		// TODO Auto-generated method stub
		System.out.println("UPI");
	}
	
}

class NEFT implements Hardik{

	@Override
	public void pay() {
		// TODO Auto-generated method stub
		System.out.println("NEFT");
	}
	
}

class Paymentbyhardik {
	
	
	void paymentservice(Hardik ser) {
		
		ser.pay();
	}
}


