package Lec42;

public interface Employe {

	
	public void writecode();
	
	
	public void test ();
	
	public void manage();
}


class SDE implements Employe
{

	@Override
	public void writecode() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void test() {
		// TODO Auto-generated method stub
		// Not required
	}

	@Override
	public void manage() {
		// TODO Auto-generated method stub
		// not required
	}
	
}

class Tester implements Employe{

	@Override
	public void writecode() {
		// TODO Auto-generated method stub
		//not required
	}

	@Override
	public void test() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void manage() {
		// TODO Auto-generated method stub
		// not required
	}
	
}

class Manager implements Employe{

	@Override
	public void writecode() {
		// TODO Auto-generated method stub
		// not 
	}

	@Override
	public void test() {
		// TODO Auto-generated method stub
		// not 
	}

	@Override
	public void manage() {
		// TODO Auto-generated method stub
		
	}
	
}