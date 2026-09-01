package lec31;

public class Maximum_Sum_Path_in_Two_Arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int []arr = {2,3,7,10,12,15,30,34};
// TODO Auto-generated method stub
int []arr2 = {1,5,7,8,10,15,16,19};
System.out.println(ans(arr, arr2));
	}

	
	public static int ans(int []arr  , int []brr) {
		
		int ans =0;
		int i=0;//arr
		int j =0;//brr
		int p=0 ;//arr start
		int q= 0;//brr start
		
		while(i<arr.length&&j<brr.length) {
			
			
			if(arr[i]<brr[j]) {
				i++;
			}else if (brr[j]<arr[i]) {
				j++;
			}else {
				int sum1 =0;
				int sum2=0;
				
				for (int k = p; k <=i; k++) {
					sum1 = sum1+arr[k];
				}
				for (int k = q; k <=j; k++) {
					sum2 = sum2+brr[k];
				}
				
				ans = ans+Math.max(sum1, sum2);
				i++;
				j++;
				p=i;
				q=j;
				
			}
		}
		
		if(i==arr.length) {
			for (int k = q; k < brr.length; k++) {
				ans = ans+brr[k];
			}
		}else if(j==brr.length) {
			for (int k = p; k < arr.length; k++) {
				ans = ans+arr[k];
			}
		}
		
		return ans;
		
		
		
	}
}
