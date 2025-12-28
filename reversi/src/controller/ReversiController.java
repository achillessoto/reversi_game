/**
 * @author Luke Zeman
 * @author Achilles Soto
 * Assignment: CSC 335 Project 5
 * File: ReversiController.java
 * Date: 11/10/2025
 * 
 * Description: Connects the view with the model, executing game commands
 * 				by calling the appropriate methods from the model class.
 */

package controller;

import board.ReversiBoard;
import model.ReversiModel;

/**
 * This class defines methods to call the model class to execute game commands,
 * connecting the view with the model.
 */
public class ReversiController {
	private ReversiModel model;
	
	/**
	 * Allows for an instance of this class to be made and sets the model
	 * 
	 * @param model ReversiModel which will handle all game logic
	 */
	public ReversiController(ReversiModel model) {
		this.model = model;
	}
	
	/**
	 * Gets the count for the number black pieces on the board from model
	 * @return a int which is the number of black pieces
	 */
	public int getBlackCount() {
		return model.getBlackCount();
	}
	
	/**
	 * Gets the count for the number white pieces on the board from model
	 * @return a int which is the number of white pieces
	 */
	public int getWhiteCount() {
		return model.getWhiteCount();
	}
	
	/**
	 * Retrieves whoever's current turn it is for the game from model
	 * @return a char which represents the color of a player's pieces
	 */
	public char getPlayerTurn() {
		return model.getPlayerTurn();
	}
	
	/**
	 * Prepares the board accordingly for the next turn through model
	 * 
	 * @param player - char representing a player
	 */
	public void prepareOppNextMove(char player) {
		model.prepareOppNextMove(player);
	}

	/**
	 * This method enters a valid move on the current board for the user
	 * 
	 * @param i - int representing the column of the move
	 * @param j - int representing the row of the move
	 */
	public void humanTurn(int i, int j) {
		model.humanTurn(i, j);
	}
	
	/**
	 * This method enters a valid move on the current board for the computer
	 */
	public void computerTurn() {
		model.computerTurn();
	}
	
	/**
	 * Retrieves the selected move for the computer through an array [row, col]
	 * @return an array of ints that holds the computer's next move
	 */
	public int[] getComMove() {
		return model.getComMove();
	}
	
	/**
	 * Checks if the game is over through model
	 * @return a boolean where true is game over and false keep going
	 */
	public boolean isGameOver() {
		return model.isGameOver();
	}
	
	/**
	 * Retrieves the current game board
	 * @return an array of an array list of chars which represents the board
	 */
	public char[][] getGrid() {
		return model.getGrid();
	}
	
	/**
	 * Retrieves the game board class for game saving
	 * @return a ReversiBoard initialized object
	 */
	public ReversiBoard getBoard() {
		return model.getBoard();
	}

}