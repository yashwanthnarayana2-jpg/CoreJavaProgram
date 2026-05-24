 package com.projects;

import java.util.Scanner;

public class TicTocToe {
	
	static char player = 'X';

	public static void Display(char[][] arr) {

		for (char a[] : arr) {
			System.out.print('|');
			
			for (char a1 : a) {
				
				System.out.print(a1 + " |");
			}
			System.out.println();
		}

	}

	public static boolean hasWon(char[][] arr, char player) {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				if (arr[0][j] == player && arr[1][j] == player && arr[2][j] == player) {
					return true;
				}
				if (arr[i][0] == player && arr[i][1] == player && arr[i][2] == player) {
					return true;
				}
				if (arr[0][0] == player && arr[1][1] == player && arr[2][2] == player) {
					return true;
				}
				if (arr[0][2] == player && arr[1][1] == player && arr[2][0] == player) {
					return true;

				}
			}
		}
		return false;
	}

	public static boolean isDraw(char[][] arr) {
		for (int i = 0; i < 3; i++) {
			
			for (int j = 0; j < 3; j++) {
				if (arr[i][j] == ' ') {
					return false;
				}
			}
		}

		return true;

	}

	public static void main(String[] args) {
		Scanner src = new Scanner(System.in);
		char arr[][] = { { ' ', ' ', ' ' }, { ' ', ' ', ' ' }, { ' ', ' ', ' ' } };

		
		while (true) {
			
			System.out.println("----------");
//			System.out.println('|');
			Display(arr);
			System.out.println("----------");
			System.out.println();
			System.out.println("Player " + player + " enter row and col [0-2] :");
			int row = src.nextInt();
			int col = src.nextInt();
			if (row < 0 || row > 2 || col < 0 || col > 3 || arr[row][col] != ' ') {
				System.out.println("Invalid place !!! ");
				continue;
			}
			arr[row][col] = player;
			if (hasWon(arr, player)) {
				Display(arr);
				System.out.println("player " + player + " won!!!");
				break;
			}
			if (isDraw(arr)) {
				Display(arr);
				System.out.println("It is a Draw!!!");
				break;
			}
			player = (player == 'X') ? 'O' : 'X';

		}
		src.close();
	}

}