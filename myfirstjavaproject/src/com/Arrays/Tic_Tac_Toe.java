package com.Arrays;

import java.util.Scanner;

public class Tic_Tac_Toe {
	static char[][] board = new char[3][3];
	static char player = 'X';
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board.length; j++) {
				board[i][j] = ' ';

			}
		}
		System.out.println("Start the Game!!!!!!!!!!");
		while (true) {
			printBoard();
			System.out.println(player + "'s turn!!");
			System.out.println("please choose row(0-2)");
			int row = sc.nextInt();
			System.out.println("please choose col(0-2)");
			int col = sc.nextInt();
			System.out.println("(" + row + "," + col + ")");
			if (row < 0 || row > 2 || col < 0 || col > 2 || board[row][col] != ' ') {
				System.out.println("Invalid move please choose again");
				continue;
			}
			board[row][col] = player;
			if (checkWinner()) {
				System.out.println(player + " is Winner");
				printBoard();
				break;

			}
			if (isBoardFull()) {
				System.out.println("Board is Full match is drawn !! wow!!");
				printBoard();
				break;
			}
			player = (player == 'X') ? 'O' : 'X';
		}
	}

	private static boolean isBoardFull() {
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board.length; j++) {
				if (board[i][j] == ' ') {
					return false;
				}
			}
		}
		return true;
	}

	private static boolean checkWinner() {
		for (int i = 0; i < board.length; i++) {
			if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
				return true;
			}
		}
		for (int i = 0; i < board.length; i++) {
			if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
				return true;
			}
		}
		for (int i = 0; i < board.length; i++) {
			if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
				return true;
			}
		}
		for (int i = 0; i < board.length; i++) {
			if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
				return true;
			}
		}
		return false;

	}

	private static void printBoard() {
		System.out.println("---------");
		for (int i = 0; i < board.length; i++) {
			System.out.println("|  ");
			for (int j = 0; j < board.length; j++) {
				System.out.print(board[i][j] + "| ");
				;

			}
			System.out.println();
			System.out.println("--------");

		}

	}
}