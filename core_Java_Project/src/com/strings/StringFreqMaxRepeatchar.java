package com.strings;

public class StringFreqMaxRepeatchar {

	public static void main(String[] args) {
		 String str="javvaggavvv";
		 int max=0;
		 char c=' ';
		 char ch[]=str.toCharArray();
		 boolean flag[]=new boolean[str.length()];
		 for(int i=0;i<ch.length;i++) {
			 int count=0;
			 if(flag[i]) continue;
			 for(int j=0;j<ch.length;j++) {
				 if(ch[i]==ch[j]) {
					 flag[j]=true;
					 count++;
				 }
			 }
			 if(max<count) {
				 max=count;
				 c=ch[i];
			 }
		 }
		 System.out.println(c);
		 
	}

}
