package Lec46;

import java.util.Arrays;

public class Mincost {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int []arr = {1,100,1,1,1,100,1,1,100,1};
int []dp = new int [arr.length];
Arrays.fill(dp, -1);
int f = mincost(arr, 0,dp);
int s = mincost(arr, 1,dp);


System.out.println(Math.min(f, s));
	}

	
	public static int mincost(int []arr , int i ,int []dp) {
		if(i>=arr.length) {
			return 0;
		}
		
		if(dp[i]!=-1) {
			return dp[i];
		}
		
		int fs = mincost(arr, i+1,dp);//i-1
		int ss  = mincost(arr, i+2,dp);//i-2
		
		
		int self = arr[i];
		// dp[i] = Math.min(dp[i-1], dp[i-2)+arr[i]
		dp[i]= Math.min(fs, ss)+self;
		return Math.min(fs, ss)+self;
	}
	public static int BU(int []arr ) {
		
		int []dp = new int [arr.length];
		dp[0]=arr[0];
		dp[1]=arr[1];
		
		for (int i = 2; i < dp.length; i++) {
			dp[i]=Math.min(dp[i-1], dp[i-2])+arr[i];
		}
		
		return Math.min(dp[dp.length-1], dp[dp.length-2]);
	}
}
	
	
	
	
	
	
	
	
	
	
	