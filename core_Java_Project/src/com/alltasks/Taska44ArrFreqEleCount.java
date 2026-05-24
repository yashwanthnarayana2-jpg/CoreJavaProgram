package com.alltasks;

public class Taska44ArrFreqEleCount {

	public static void main(String[] args) {
		int arr[] = { 1, 2, 1, 3, 4, 1, 2, 5, 4, 6 };
		boolean flag[] = new boolean[arr.length];
		for (int i = 0; i < arr.length; i++) {
			int count = 0;
			if (flag[i]) {
				continue;
			}
			for (int j = 0; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;
					flag[j] = true;
				}
			}
			System.out.println(arr[i] + " occurance: " + count + " times");
		}

	}

}
