/**
 * @author Luke Zeman
 * @author Achilles Soto
 * Assignment: CSC 335 Project 5
 * File: ReversiModel.java
 * Date: 11/10/2025
 * 
 * Description: This class handles all the game logic, making moves 
 * 				for the user and the computer while also updating the
 * 				game board accordingly.
 */

package model;

import java.util.Observable;
import board.ReversiBoard;

/**
 * This class defines methods to handle game logic, including making moves
 * for both the user and the computer, updating the game board, and checking
 * for game-over conditions.
 */
public class ReversiModel extends Observable {
	private ReversiBoard board;
	private ReversiMoveHandler mover;
	private char[][] grid;
	
	/**
	 * Allows for an instance of this class to be made and sets up variables
	 * for a new game.
	 */
	public ReversiModel() {
		board = new ReversiBoard();
		grid = board.getBoard();
		mover = new ReversiMoveHandler(grid);
		mover.setMoves(board.getPlayerTurn());
		mover.addMovesToBoard();
	}
	
	/**
	 * Allows for an instance of this class to be made and sets up variables
	 * for a loaded game.
	 * @param loadedBoard -- a ReversiBoard object representing a previously saved game
	 */
	public ReversiModel(ReversiBoard loadedBoard) {
		board = loadedBoard;
		grid = board.getBoard();
		mover = new ReversiMoveHandler(grid);
		mover.setMoves(board.getPlayerTurn());
		mover.addMovesToBoard();
	}

	/**
	 * This method enters a valid move on the current board for the user
	 * 
	 * @param row - int representing the row of the move
	 * @param col - int representing the column of the move
	 */
	public void humanTurn(int col, int row) {
		char player = 'w';
				
		// Places down move and syncs up mover's board
		grid[row][col] = player;
		mover.setBoard(grid);
		
		// Flips all captured pieces
		mover.flipOppD(row,col, player);
		mover.flipOppH(row,col, player);
		mover.flipOppV(row,col, player);

		grid = mover.updateBoard();
		
		// Sync's ReversiBoard with model grid
		board.setBoard(grid);
		
		prepareOppNextMove(player);
		setChanged();
		notifyObservers(board);
	}
	
	/**
	 * This method enters a valid move on the current board for the computer
	 */
	public void computerTurn() {
		char player = 'b';
		int moves[] = mover.selectComMove();
		int row = moves[0];
		int col = moves[1];
				
		// Places down move and syncs up mover's board
		grid[row][col] = player;
		mover.setBoard(grid);
		
		// Flips all captured pieces
		mover.flipOppD(row,col, player);
		mover.flipOppH(row,col, player);
		mover.flipOppV(row,col, player);

		grid = mover.updateBoard();
		
		// Sync's ReversiBoard with model grid
		board.setBoard(grid);

		prepareOppNextMove(player);
		setChanged();
		notifyObservers(board);
	}
	
	/**
	 * Checks if both players no longer have any possible moves to make
	 * @return a boolean where true is game over and false keep going
	 */
	public boolean isGameOver() {
		// Creates moves for white
		mover.setMoves('w');
		boolean whiteMoves = mover.hasAvailableMoves();
		
		// Creates moves for black
		mover.setMoves('b');
		boolean blackMoves = mover.hasAvailableMoves();
				
		// Returns true if both players don't have moves
		return (!blackMoves && !whiteMoves);
	}
	/**
	 * Used for setting a fixed board grid for testing.
	 * 
	 * @param input -- a grid of characters
	 */
	public void setGrid(char input[][]) {
		mover.setBoard(input);
		grid = input;
	}
	
	/**
	 * Prepares the board accordingly for the next turn
	 * @param player - a char representing the player
	 */
	public void prepareOppNextMove(char player) {
		char opp = 'b';
		if (player == 'b') opp = 'w';
		
		// Switches player turns
		board.setPlayerTurn(opp);
		clearNextMoves();
		mover.setMoves(board.getPlayerTurn());
		
		// If the next player has no moves to make 
		if (!mover.hasAvailableMoves()) {
			board.setPlayerTurn(player);
			mover.setMoves(player);
		}
		
		if (board.getPlayerTurn() == 'w') {
			mover.addMovesToBoard();
			grid = mover.updateBoard();
		}
		
		// Sync up ReversiBoard with model grid
		board.setBoard(grid);
	}
	
	/**
	 * Retrieves the selected move for the computer through an array [row, col]
	 * @return an array of ints that holds the computer's next move
	 */
	public int[] getComMove() {
		return mover.selectComMove();
	}
	
	/**
	 * Retrieves whoever's current turn it is for the game
	 * @return a char which represents the color of a player's pieces
	 */
	public char getPlayerTurn() {
		return board.getPlayerTurn();
	}
	
	/**
	 * Gets the count for the number black pieces on the board
	 * @return a int which is the number of black pieces
	 */
	public int getBlackCount() {
		return board.pieceCount()[0];
	}
	
	/**
	 * Gets the count for the number white pieces on the board
	 * @return a int which is the number of white pieces
	 */
	public int getWhiteCount() {
		return board.pieceCount()[1];
	}
	
	/**
	 * Resets moves the user didn't use
	 */
	public void clearNextMoves() {
		for (int i = 0; i < grid.length; i ++) {
			for (int j = 0; j < grid[i].length; j ++) {
				if (grid[i][j] == '*') grid[i][j] = '\0';
			}
		}
		mover.setBoard(grid);
	}
	
	/**
	 * Retrieves the current game board
	 * @return an array of an array list of chars which represents the board
	 */
	public char[][] getGrid() {
		return grid;
	}
	
	/**
	 * Retrieves the game board class for game saving
	 * @return a ReversiBoard initialized object
	 */
	public ReversiBoard getBoard() {
		return board;
	}

}