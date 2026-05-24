package com.arrays;

public class AlgoLinearSearch {

	public static void main(String[] args) {
		 int [] nums= {2,3,-1,10,6,9,7,5,13,16};
		 int target =-1;
		 int res=linearSearch(nums,target);
		 if(res!=-1) {
			 System.out.println("element is found at index:"+res);
		 }
		 else {
			 System.out.println("element is not found!!");
		 }
	}

	public static int linearSearch(int[] nums, int target) {
		for(int i=0;i<nums.length;i++) {
		 if(nums[i]==target) {
			 return i;
		 }
		 }
		return -1;
	}

}
