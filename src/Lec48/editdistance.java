package Lec48;

import java.util.Arrays;

public class editdistance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1 = "FOOD";
		String s2 = "MONEY";
		int [][]dp = new int [s1.length()+1][s2.length()+1];
		for(int []arr:dp) {
			Arrays.fill(arr, -1);
		}
		
System.out.println(est("FOOD", "MONEY", 0, 0,dp));
	}
	
	
	public static int est(String s1 , String s2 , int i , int j,int [][]dp) {
		
		if(i==s1.length()) {
		return	s2.length()-j;
		}
		if(s2.length()==j) {
			return s1.length()-i;
		}
		int ans =0;
		Math.pow(ans, ans);
		
		if(dp[i][j]!=-1) {
			return dp[i][j];
		}
		if(s1.charAt(i)==s2.charAt(j)) {
			ans = est(s1, s2, i+1, j+1,dp);
		}else {
			int D = est(s1, s2, i+1, j,dp);
			int I = est(s1, s2, i, j+1,dp);
			int R = est(s1, s2, i+1, j+1,dp);
			ans = 1+ Math.min(Math.min(D, R), I);
			
		}
		
		dp[i][j]=ans;
		
		return ans;
		
	}
	
	

}
