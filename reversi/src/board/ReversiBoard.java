/**
 * @author Luke Zeman
 * @author Achilles Soto
 * Assignment: CSC 335 Project 5
 * File: ReversiBoard.java
 * Date: 11/10/2025
 * 
 * Description: This class handles creating/loading the game board
 * 				while also providing information that describe
 * 				current game.
 */

package board;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/**
 * Defines methods to create/load the game board and provide information 
 * about the current game state.
 */
public class ReversiBoard implements Serializable{
	private char[][] board;
	private char playerTurn;
    private static final long serialVersionUID = 1L;
	
    /**
	 * Allows for an instance of this class to be made and sets up variables
     */
	public ReversiBoard() {
		createDefaultBoard();
		playerTurn = 'w';
	}
	
	/**
	 * Saves the state of the Reversi board game into a file
	 */
	public void saveGame() {
		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("save_game.dat"))) {
			out.writeObject(this);
		} catch (IOException e) {
			e.printStackTrace();
		}
				
	}
	
	/**
	 * Fetches and loads a saved Reversi board game from a file if that file exists
	 * @return the board game object, ReversiBoard
	 */
	public static ReversiBoard loadGame() {
		File file = new File("save_game.dat");
		if (!file.exists()) {
			return null;
		}
		
		// Checks if a saved game exists
		try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
			return (ReversiBoard) in.readObject();
		} catch (IOException | ClassNotFoundException e) {
			return null;
		}
		
	}

	/**
	 * Creates the Reversi Default Grid
	 */
	public void createDefaultBoard(){
		board = new char[8][8];
		
		board[3][3] = 'w';
		board[4][4] = 'w';
		
		board[3][4] = 'b';
		board[4][3] = 'b';

	}
	
	/**
	 * This method gets the calculates the number pieces on the board for both players
	 * @return a array that holds the number of black and white pieces in that order
	 */
	public int[] pieceCount() {
		int black = 0;
		int white = 0;
		
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board[i].length; j++) {
				if (board[i][j] == 'b') black++;
				else if (board[i][j] == 'w') white++;
			}
		}
		
		return (new int[] {black, white});
	}
	
	/**
	 * Returns the character of whoever's turn it is
	 * @return a char representing the current player's turn
	 */
	public char getPlayerTurn() {
		return playerTurn;
	}
	
	/**
	 * This function sets a player's turn
	 * @param turn - a char that playerTurn will be set
	 */
	public void setPlayerTurn(char turn) {
		playerTurn = turn;
	}
	
	/**
	 * Retrieves the game board array
	 * @return an array of arrays of chars representing the game board
	 */
	public char[][] getBoard(){
		return board;
	}
	
	/**
	 * Sets the current game board to a inputted array of arrays of chars
	 * @param board - an array of arrays of chars
	 */
	public void setBoard(char[][] board) {
		this.board = board;
	}
}
