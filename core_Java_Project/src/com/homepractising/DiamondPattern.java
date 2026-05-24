package com.homepractising;

public class DiamondPattern {

	public static void main(String[] args) {
		 for(int i=1;i<=5;i++) {
			 for(int j=6;j>i;j--) {
				 System.out.print(" ");
			 }
			 for(int k=0;k<i;k++) {
				 System.out.print("* ");
				 // System.out.print("*");  leftright
			 }
			 System.out.println();
		 }
		 for(int i=6;i>0;i--) {
			 for(int j=6;j>i;j--) {
				 System.out.print(" ");
			 }
			 for(int k=0;k<i;k++) {
				 System.out.print("* ");
				 // System.out.print("*");  leftright
			 }
			 System.out.println();
		 }

	}

}
