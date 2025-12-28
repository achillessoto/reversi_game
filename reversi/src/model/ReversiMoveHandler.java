/**
 * @author Luke Zeman
 * @author Achilles Soto
 * Assignment: CSC 335 Project 5
 * File: ReversiMoveHandler.java
 * Date: 11/10/2025
 * 
 * Description: This class handles all move related logic, taking care of human
 * 				computer moves and recording and presenting moves for the human.
 */

package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

/**
 * Defines methods to handle move-related logic, including managing human
 * and computer moves, as well as recording and presenting available moves for the human player.
 */
public class ReversiMoveHandler {
	private char[][] board;
	private HashMap<Integer, ArrayList<int[]>> moves;


	/**
	 * Allows for an instance of this class to be made and sets up variables.
	 * @param board - an array of arrays of chars representing the game board
	 */
	public ReversiMoveHandler(char[][] board) {
		this.board = board;
		moves = new HashMap<>();
	}
	
	/**
	 * Allows for model to update its board after moves were handled in this 
	 * current board.
	 * @return an array of arrays of chars representing the game board
	 */
	public char[][] updateBoard(){
		return board;
	}
	
	/**
	 * Syncs this classes board with model's board
	 * @param board - an array of arrays of chars representing the game board
	 */
	public void setBoard(char[][] board) {
		this.board = board;
	}
	
	/**
	 * This method selects a move that takes the most number of pieces
	 * @return an array of size two, holding the row and col indices
	 */
	public int[] selectComMove() {
		int max = 0;
		int index = 0;
		// Default non usable move
		int[] result = {-1,-1};
		ArrayList<Integer> keys = new ArrayList<>(moves.keySet());
		
		// Selects the move that takes the most pieces
		for (int i = 0; i < keys.size() ; i++) {
				if (keys.get(i) > max) {
					index = i;
					max = keys.get(i);
				}
		}
		
		// Randomly selects moves when there's multiple moves that take the same number of pieces
		if (moves.get(keys.get(index)).size() > 1) {
	        Random rand = new Random();
	        int randInt = rand.nextInt(moves.get(keys.get(index)).size());
	        result = moves.get(keys.get(index)).get(randInt);
		}
		// Selects the only possible move that takes the most pieces
		else {
			result = (moves.get(keys.get(index))).get(0);
		}
		
		return result;
	}
	
	/**
	 * Adds available moves to the HashMap moves
	 * @param count - an int which holds the number of pieces that would be taken
	 * @param i - an int which is the row
	 * @param j - an int which is the column
	 */
	public void addMoves(int count, int i, int j) {
		if (moves.containsKey(count)) {
			moves.get(count).add(new int[] {i,j});
		}
		else {
			ArrayList<int[]> list = new ArrayList<>();
			list.add(new int[] {i, j});
			moves.put(count, list);
		}
	}
	
	/**
	 * Checks if any moves are possible to be made based on "moves" HashMap
	 * @return a boolean where true means there are moves and vice versa
	 */
	public boolean hasAvailableMoves() {
		return (moves.size() != 0);
	}
	
	/**
	 * This method adds available moves on the board for the user to choose from
	 */
	public void addMovesToBoard() {
		ArrayList<ArrayList<int[]>> indices = new ArrayList<>(moves.values());
		// Iterates ArrayList(s)
		for (int i = 0; i < indices.size(); i++) {
			// Iterates Array(s)
			for (int j = 0; j < indices.get(i).size(); j++) {
				// Sets saved indices to the available move char '*'
				int[] pair = indices.get(i).get(j);
				board[pair[0]][pair[1]] = '*';
			}
		}
	}
	
	/**
	 * Fills in the moves HashMap depending on the player
	 * @param player - a char representing either black or white
	 */
	public void setMoves(char player) {
		// Resets moves HashMap to avoid conflicts
		moves = new HashMap<>();
		
		for (int i = 0; i < board.length; i ++) {
			for (int j = 0; j < board[i].length; j ++) {
				if (board[i][j] == player) {
					nextMoveD(i, j, player);
					nextMoveV(i, j, player);
					nextMoveH(i, j, player);
				}
			}
		}
		
	}
	
	/**
	 * This method flips opponent pieces trapped by the player any direction diagonally
	 * 
	 * @param row - int representing the row of the move
	 * @param col - int representing the column of the move
	 * @param player - char representing the player color
	 */
	private void nextMoveD(int row, int col, char player) {
		// Determine's opponent's piece color
		char opp = 'b';
		if (player == 'b') opp = 'w';
		
		int i = row - 1; int j = col - 1; int count = 0;
		// Check upper left diagonal
		if (checkDirection(row, col, -1, -1, player) == -1) {
			while (board[i][j] == opp) {
				i--; j--; count++;
			}
			addMoves(count, i, j);
		}
		// Check lower right diagonal
		if (checkDirection(row, col, 1, 1, player) == -1) {
			i = row + 1; j = col + 1; count = 0;
			while (board[i][j] == opp) {
				i++; j++; count++;
			}
			addMoves(count, i, j);
		}
		// Check lower left diagonal
		if (checkDirection(row, col, 1, -1, player) == -1) {
			i = row + 1; j = col - 1; count = 0;
			while (board[i][j] == opp) {
				i++; j--; count++;
			}
			addMoves(count, i, j);
		}
		// Check upper right diagonal
		if (checkDirection(row, col, -1, 1, player) == -1) {
			i = row - 1; j = col + 1; count = 0;
			while (board[i][j] == opp) {
				i--; j++; count++;
			}
			addMoves(count, i, j);
		}
	}
	
	/**
	 * This method flips opponent pieces trapped by the player any direction vertically
	 * 
	 * @param row - int representing the row of the move
	 * @param col - int representing the column of the move
	 * @param player - char representing the player color
	 */
	private void nextMoveV(int row, int col, char player) {
		// Determine's opponent's piece color
		char opp = 'b';
		if (player == 'b') opp = 'w';
		
		int i = row - 1; int j = col; int count = 0;
		// Check upper vertical
		if (checkDirection(row, col, -1, 0, player) == -1) {
			while (board[i][j] == opp) {
				i--; count++;
			}
			addMoves(count, i, j);
		}
		// Check lower vertical
		if (checkDirection(row, col, 1, 0, player) == -1) {
			i = row + 1; j = col; count = 0;
			while (board[i][j] == opp) {	
				i++; count++;
			}
			addMoves(count, i, j);
		}
	}
	
	/**
	 * This method flips opponent pieces trapped by the player any direction horizontally
	 * 
	 * @param row - int representing the row of the move
	 * @param col - int representing the column of the move
	 * @param player - char representing the player color
	 */
	private void nextMoveH(int row, int col, char player) {
		// Determine's opponent's piece color
		char opp = 'b';
		if (player == 'b') opp = 'w';
		
		int i = row; int j = col - 1; int count = 0;
		// Check left side horizontal
		if (checkDirection(row, col, 0, -1, player) == -1) {
			while (board[i][j] == opp) {	
				j--; count++;
			}
			addMoves(count, i, j);

		}
		// Check right side horizontal
		if (checkDirection(row, col, 0, 1, player) == -1) {
			i = row; j = col + 1; count = 0;
			while (board[i][j] == opp) {	
				j++; count++;
			}
			addMoves(count, i, j);
		}
		
	}
	
	/**
	 * This method flips opponent pieces trapped by the player any direction diagonally
	 * 
	 * @param row - int representing the row of the move
	 * @param col - int representing the column of the move
	 * @param player - char representing the player color
	 */
	public void flipOppD(int row, int col, char player) {
		int i = row - 1; int j = col - 1;
		// Check upper left diagonal
		if (checkDirection(row, col, -1, -1, player) == 1) {
			while (board[i][j] != player) {
				board[i][j] = player;
				i--; j--; 
			}
		}
		// Check lower right diagonal
		if (checkDirection(row, col, 1, 1, player) == 1) {
			i = row + 1; j = col + 1;
			while (board[i][j] != player) {
				board[i][j] = player;
				i++; j++; 
			}
		}
		// Check lower left diagonal
		if (checkDirection(row, col, 1, -1, player) == 1) {
			i = row + 1; j = col - 1;
			while (board[i][j] != player) {
				board[i][j] = player;
				i++; j--; 
			}
		}
		// Check upper right diagonal
		if (checkDirection(row, col, -1, 1, player) == 1) {
			i = row - 1; j = col + 1;
			while (board[i][j] != player) {
				board[i][j] = player;
				i--; j++; 
			}
		}
	}
	
	/**
	 * This method flips opponent pieces trapped by the player any direction vertically
	 * 
	 * @param row - int representing the row of the move
	 * @param col - int representing the column of the move
	 * @param player - char representing the player color
	 */
	public void flipOppV(int row, int col, char player) {
		int i = row - 1; int j = col;
		// Check upper vertical
		if (checkDirection(row, col, -1, 0, player) == 1) {
			while (board[i][j] != player) {
				board[i][j] = player;
				i--; 
			}
		}
		// Check lower vertical
		if (checkDirection(row, col, 1, 0, player) == 1) {
			i = row + 1; j = col;
			while (board[i][j] != player) {
				board[i][j] = player;
				i++;
			}
		}
	}
	
	/**
	 * This method flips opponent pieces trapped by the player any direction horizontally
	 * 
	 * @param row - int representing the row of the move
	 * @param col - int representing the column of the move
	 * @param player - char representing the player color
	 */
	public void flipOppH(int row, int col, char player) {
		int i = row; int j = col - 1;
		// Check left side horizontal
		if (checkDirection(row, col, 0, -1, player) == 1) {
			i = row; j = col - 1;
			while (board[i][j] != player) {
				board[i][j] = player;
				j--; 
			}
		}
		// Check right side horizontal
		if (checkDirection(row, col, 0, 1, player) == 1) {
			i = row; j = col + 1;
			while (board[i][j] != player) {
				board[i][j] = player;
				j++; 
			}
		}
	}
	/**
	 * This method determines if there's an opponent piece trapped between player's pieces
	 * 
	 * @param row - int representing the row of the move
	 * @param col - int representing the column of the move
	 * @param rDir - int representing which way we move through the rows
	 * @param cDir - int representing which way we move through the columns
	 * @param player - char representing the player color
	 * @return a boolean where true means theres a opp piece trapped and vice versa
	 */
	private int checkDirection(int row, int col, int rDir, int cDir, char player) {

		int i = row + rDir; int j = col + cDir;
		boolean oppExist = false;
		int status = 0;
		
		// Determine's opponent's piece color
		char opp = 'b';
		if (player == 'b') opp = 'w';
		
		// Iterates through the inputted direction safely searching for player's piece
		while ((i <= 7 && i >= 0 && j <= 7 && j >= 0) && board[i][j] == opp){
			oppExist = true;
			i += rDir; j += cDir;
		}
		
		// returns 1 if theres a trapped opponent piece between player's pieces, for flipping opp pieces
		if (oppExist && (i <= 7 && i >= 0 && j <= 7 && j >= 0) && board[i][j] == player) {
			status = 1;
		}
		// Empty space here and returns -1 for it being a possible move
		else if (oppExist && (i <= 7 && i >= 0 && j <= 7 && j >= 0) && (board[i][j] == '\0' || board[i][j] == '*')) {
			status = -1;
		}
		
		return status;
	}
}
