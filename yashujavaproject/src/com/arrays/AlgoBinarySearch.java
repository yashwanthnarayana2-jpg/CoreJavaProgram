package com.arrays;

 import java.util.Arrays;
public class AlgoBinarySearch {

	public static void main(String[] args) {
		int[] arr = { 4, 3, 2, 1 };
		Arrays.sort(arr);
		int target =2;
		int mid;
		int res=-1;
		int left=0,right=arr.length-1;
		while(left<=right) {
			mid=(left+right)/2;
			if(arr[mid]==target) {
				res=mid;
				break;
			}
			else if(arr[mid]<target) {
				left=mid+1;
			}
			else {
				right=mid-1;
			}
		}
		if(res!=-1) {
		System.out.println("element is found: "+res);}
		else {
			System.out.println("element not found!!");
		}
	}

}
