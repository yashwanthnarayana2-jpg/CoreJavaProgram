package com.strings;

public class StringSortWordsbasednum {

	public static void main(String[] args) {
		String str = "going2 to3 at5 VCube6 KPHB7 institute4 iam1";
		String words[] = str.split(" ");
		String res[] = new String[words.length];
		for (String word : words) {
			int pos = word.charAt(word.length() - 1) - '0';
			res[pos - 1] = word.substring(0, word.length() - 1);
		}
		for (String s : res) {
			System.out.print(s + " ");
		}
	}

}
