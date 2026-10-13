package Lec41;

public class Usableclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Paymentbyhardik obj = new Paymentbyhardik();

obj.paymentservice(new UPI());
obj.paymentservice(new NEFT());
	}

}
