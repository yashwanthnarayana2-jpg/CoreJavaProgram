package com.strings;

public class StringCharCount {

	public static void main(String[] args) {
		 String str="Yashwanth";
		  int max=0;
		  char maxchar=' ';
		 char c[]=str.toCharArray();
		 boolean b[]=new boolean[str.length()];
		 for(int i=0;i<c.length;i++) {
			 int count=0;
			 if(b[i]) {continue;
				 }
			 for(int j=0;j<c.length;j++) {
				 if(c[i]==c[j]) {
					 count++;
					 b[j]=true;
				 }
			 }
		System.out.println("count of "+(char)c[i]+":"+count);
			 if(count>max) {
				 max=count;
				 maxchar=c[i];
			 }
			 }
		 System.out.println(max);
		 System.out.println(maxchar);
}
}
