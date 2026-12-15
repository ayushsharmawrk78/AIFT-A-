package LEC49;

import java.util.Arrays;

public class ZERO_ONE_KNAPSACK {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int []weight = {1,4,3,2};
int []cost= {5,7,10,9};
int capacity = 6;
int [][]dp = new int [capacity+1][cost.length];

for(int []arr :dp) {
	Arrays.fill(arr, -1);
}
System.out.println(knap(weight, cost, 6, 0,dp));
	}
	
	
	public static int knap(int []weights , int []cost, int cap, int i,int [][]dp ) {
		
		if(cap==0||i==weights.length) {
			return 0;
		}
		if(cap<0) {
			return 0;
		}
		
		int inc =0;
		int exc =0;
		if(dp[cap][i]!=-1) {
			return dp[cap][i];
		}
		
		if(cap>=weights[i]) {
			inc = cost[i]+knap(weights, cost, cap-weights[i], i+1,dp);
		}
		exc = knap(weights, cost, cap, i+1,dp);
		
		return dp[cap][i]=Math.max(inc, exc);
	}

}
