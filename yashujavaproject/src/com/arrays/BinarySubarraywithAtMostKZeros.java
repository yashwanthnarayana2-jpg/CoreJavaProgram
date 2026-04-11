package com.arrays;


public class BinarySubarraywithAtMostKZeros {

	public static void main(String[] args) {
		  
		 int arr[]= {1,1,1,0,0,0,1,1,1,1,0};
	        int k = 2;

	        int left = 0, zeros = 0, max = 0;
	        for(int r=1;r<=arr.length;r++) {
	        	if(arr[r]==0) {
	        		zeros++;
	        	}
	        	while(zeros>k) {
	        			 zeros--;																																																																																					
	        	}
	        	left++;
	        	max=Math.max(max, r-left+1);
	        }
	       System.out.println(max); 
	}

}
