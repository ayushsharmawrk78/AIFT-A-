package Lec42;

public interface Messagesystem {

	
	public void message();
}

class Email implements Messagesystem{

	@Override
	public void message() {
		// TODO Auto-generated method stub
		
	}
	
}

class SMS implements Messagesystem{

	@Override
	public void message() {
		// TODO Auto-generated method stub
		
	}
	
}

class Whatsapp implements Messagesystem{

	@Override
	public void message() {
		// TODO Auto-generated method stub
		
	}
	
}


class Notification2 {
	
	
	public void notify2(Messagesystem obj) {
		obj.message();
	}
	
	public static void main(String[] args) {
		
		
		Notification2 obj = new Notification2();
		
		
		obj.notify2(new Email());
	}
}
