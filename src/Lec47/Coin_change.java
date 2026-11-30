package Lec47;

import java.util.Arrays;

public class Coin_change {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int amount =0;
		int []arr = {1,2,5};
		
		int [][]dp = new int [arr.length][amount+1];
		
		for(int []arr2 :dp) {
			Arrays.fill(arr2,-1 );
		}
		
	}
	
	public static int ans(int []arr , int amount , int i,int [][]dp) {
		if(amount==0) {
			return 1;
		}
	if(i==arr.length) {
		return 0;
	}
	
		
		if(amount<0) {
			return 0;
		}
		
		if(dp[i][amount]!=-1) {
			return dp[i][amount];
		}
		int inc = 0;
		int exc =0;
		if(amount>=arr[i]) {
			inc = ans(arr, amount-arr[i], i,dp);
		}
		exc = ans(arr, amount, i+1,dp);
	 dp[i][amount]=inc+exc;
	 return inc+exc;
	}

}
