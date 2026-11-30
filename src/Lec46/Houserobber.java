package Lec46;

import java.util.Arrays;

public class Houserobber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int []arr = {2,0,0,100};
		int []dp = new int [arr.length];
		Arrays.fill(arr, -1);
		System.out.println(Houserob(arr, 0,dp));
	}
	public static int  Houserob(int []arr,int i , int []dp) {
		if(i>=arr.length) {
			return 0;
		}
		
		if(dp[i]!=-1) {
			return dp[i];
		}
		int rob = Houserob(arr, i+2,dp)+arr[i];
		int dn = Houserob(arr, i+1,dp);
		
		dp[i]=Math.max(dn, rob);
		return Math.max(dn, rob);
	}

}
