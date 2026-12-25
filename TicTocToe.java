package com.Arrays;

import java.util.Scanner;

public class TicTocToe {

	static char[][] board = new char[3][3];
	static char player = 'X';

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board.length; j++) {
				board[i][j] = ' ';
			}
		}
		System.out.println("Start the game....");
		while (true) {
			printBoard();
			System.out.println(player + "'s turn");
			System.out.println("Please choose  row(0-2)");
			int row = sc.nextInt();
			System.out.println("Please choose  col(0-2)");
			int col = sc.nextInt();
			System.out.println("(" + row + "," + col + ")");
			if (row < 0 || col > 2 || row > 2 || col < 0 || board[row][col] != ' ') {
				System.out.println("Invalid move please try again");
				continue;
			}
			board[row][col] = player;
			if (checkWinner()) {
				System.out.println(player + "is winner!!");
				printBoard();
				break;

			}
			if (isBoardFull()) {
				System.out.println("The board if full draw the match!!!");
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
			if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
				return true;
			}

		}
		for (int i = 0; i < board.length; i++) {
			if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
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
		System.out.println("----------");
		for (int i = 0; i < board.length; i++) {
			System.out.print("| ");
			for (int j = 0; j < board.length; j++) {
				System.out.print(board[i][j] + " |");
			}
			System.out.println();
			System.out.println("----------");
		}
	}

}
