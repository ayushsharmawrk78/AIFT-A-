package Lec47;

public class Boardpath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		System.out.println(1);
//		
//		
//		System.out.println(2);
//		
//		
//		System.out.println(3);
//		System.out.println(4);
//		
//		System.out.println(5);
		
		
Bp(4, 0, 4, "");

	}
	
	
	public static void Bp(int n , int cs , int target, String ans) {
		
		if(cs==target) {
			System.out.println(ans);
			return;
		}
		
		if(cs>target) {
			return;
		}
	
		
//		Bp(n, cs+1, target, ans+1);
//		Bp(n, cs+2, target, ans+2);
//		Bp(n, cs+3, target, ans+3);
		
		for (int i = 1; i <=n; i++) {
			Bp(n, cs+i, target, ans+i);
		}
		
		
	}

}
