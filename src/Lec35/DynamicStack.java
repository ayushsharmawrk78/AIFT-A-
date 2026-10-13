package Lec35;

public class DynamicStack extends Mystack{

	
	
	@Override
	public void push(int val) throws Exception {
		// TODO Auto-generated method stub
	
if(isfull()) {
	int []arr2 = new int [arr.length*2];
	
	for (int i = 0; i < arr.length; i++) {
		arr2[i]=arr[i];
	}
	
	arr=arr2;
}


super.push(val);
	}
}
