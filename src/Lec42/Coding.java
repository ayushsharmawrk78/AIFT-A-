package Lec42;

public interface Coding {

	public void writecode();
}

class SDE1 implements Coding , Testing{

	@Override
	public void writecode() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void test() {
		// TODO Auto-generated method stub
		
	}
	
}

interface Testing {
	public void test();
}

class Tester1 implements Testing{

	@Override
	public void test() {
		// TODO Auto-generated method stub
		
	}
	
}