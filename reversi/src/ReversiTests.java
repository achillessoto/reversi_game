import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

import controller.ReversiController;
import model.ReversiModel;

class ReversiTests {

	@Test
	void testMovers() {
		ReversiModel model = new ReversiModel();
		model.humanTurn(4, 2);
		char letter = (model.getBoard().getBoard())[2][4];
		
		// Set move
		assertEquals('w', letter);
		
		// Flipped piece
		char flipped = (model.getBoard().getBoard())[3][4];
		assertEquals('w', flipped);
		
		int move[] = model.getComMove();
		assertTrue((move[0] == 2 || move[0] == 4) && (move[1] == 3|| move[1] == 5));

		
		model.computerTurn();
		char letter1 = (model.getBoard().getBoard())[2][5];
		char letter2 = (model.getBoard().getBoard())[2][3];
		char letter3 = (model.getBoard().getBoard())[4][5];

		
		// Set move
		assertTrue(('b' == letter1) || ('b' == letter2) || ('b' == letter3));
		
		char flipped1 = (model.getBoard().getBoard())[3][3];
		char flipped2 = (model.getBoard().getBoard())[3][4];
		char flipped3 = (model.getBoard().getBoard())[4][4];

		
		// Flipped piece
		assertTrue(('b' == flipped1) || ('b' == flipped2) || ('b' == flipped3));
		
		// Tests prepareOppMove skip feature
		char[][] testGrid = new char[8][8];
		testGrid[3][3] = 'b';
		testGrid[3][1] = 'b';
		testGrid[3][0] = 'b';

		model.setGrid(testGrid);
		model.humanTurn(2,3);
		
		assertEquals(model.getPlayerTurn(), 'w');
	}
	
	@Test
	void testDataMethods() {
		char[][] compare = new char[8][8];
		compare[3][3] = 'w';
		compare[4][4] = 'w';
		
		compare[3][4] = 'b';
		compare[4][3] = 'b';
		
		ReversiModel model1 = new ReversiModel();
		ReversiModel model2 = new ReversiModel();
		
		int black = 0;
		int white = 0;
		
		char[][] grid = model1.getGrid();
		for (int i = 0; i < grid.length; i++) {
			for (int j = 0; j < grid[i].length; j++) {
				if (grid[i][j] == 'b') black++;
				else if (grid[i][j] == 'w') white++;
			}
		}
		
		assertTrue(Arrays.deepEquals(model1.getGrid(), model1.getBoard().getBoard()));
		assertEquals('w', model1.getPlayerTurn());
		assertTrue((black == model1.getBlackCount()) && (white == model1.getWhiteCount()));
		
		model1.humanTurn(4, 2);
		model2.humanTurn(4, 2);
		
		model1.getGrid();
	}
	
	@Test
	void testLoadBoard() {
		ReversiModel test = new ReversiModel();
		test.humanTurn(4, 2);
		ReversiModel loaded = new ReversiModel(test.getBoard());
		
		assertTrue(Arrays.deepEquals(test.getGrid(), loaded.getGrid()));

	}
	
	@Test
	void testIsGameOver() {
		char[][] testGrid = new char[8][8];
		testGrid[3][3] = 'w';

		ReversiModel test = new ReversiModel();
		test.setGrid(testGrid);
		assertTrue(test.isGameOver());
		
		testGrid[3][4] = 'b';
		test.setGrid(testGrid);
		assertFalse(test.isGameOver());
	}
	
	@Test
	void verifyController() {
		ReversiModel model = new ReversiModel();
		ReversiController control = new ReversiController(model);
		
		assertEquals(control.getPlayerTurn(), model.getPlayerTurn());
		assertEquals(control.getBlackCount(), model.getBlackCount());
		assertEquals(control.getWhiteCount(), model.getWhiteCount());
		assertEquals(control.getGrid(), model.getGrid());
		assertEquals(control.getBoard(), model.getBoard());
		assertEquals(control.isGameOver(), model.isGameOver());

		control.humanTurn(4, 2);
		char letter = (model.getBoard().getBoard())[2][4];
		
		// Set move
		assertEquals('w', letter);
		
		// Flipped piece
		char flipped = (model.getBoard().getBoard())[3][4];
		assertEquals('w', flipped);
		
		int move[] = control.getComMove();
		assertTrue((move[0] == 2 || move[0] == 4) && (move[1] == 3|| move[1] == 5));

		
		control.computerTurn();
		char letter1 = (model.getBoard().getBoard())[2][5];
		char letter2 = (model.getBoard().getBoard())[2][3];
		char letter3 = (model.getBoard().getBoard())[4][5];

		
		// Set move
		assertTrue(('b' == letter1) || ('b' == letter2) || ('b' == letter3));
		
		char flipped1 = (model.getBoard().getBoard())[3][3];
		char flipped2 = (model.getBoard().getBoard())[3][4];
		char flipped3 = (model.getBoard().getBoard())[4][4];

		
		// Flipped piece
		assertTrue(('b' == flipped1) || ('b' == flipped2) || ('b' == flipped3));
		
		control.prepareOppNextMove('b');
		
		assertEquals(control.getPlayerTurn(), 'w');
	}
	
	@Test
	void testSingleComMove() {
		ReversiModel model = new ReversiModel();
		
		model.computerTurn();

		char[][] testGrid = new char[8][8];
		testGrid[3][5] = 'w';
		testGrid[3][4] = 'w';
		testGrid[3][3] = 'w';
		testGrid[3][2] = 'w';
		testGrid[3][1] = 'w';
		testGrid[3][0] = 'b';

		model.setGrid(testGrid);
		model.humanTurn(6, 3);
		model.computerTurn();
	}
	
	@Test
	void testDiagonalMove() {
		ReversiModel model = new ReversiModel();
		
		model.computerTurn();

		char[][] testGrid = new char[8][8];
		testGrid[7][7] = 'b';
		testGrid[5][5] = 'w';
		testGrid[4][4] = 'w';
		testGrid[2][2] = 'w';
		testGrid[1][1] = 'w';
		testGrid[0][0] = 'b';

		model.setGrid(testGrid);
		model.humanTurn(6, 6);
		model.computerTurn();
		
		testGrid = new char[8][8];
		testGrid[7][0] = 'b';
		testGrid[6][1] = 'b';
		testGrid[5][2] = 'w';
		testGrid[4][3] = 'w';
		testGrid[2][5] = 'w';
		testGrid[1][6] = 'w';
		testGrid[0][7] = 'b';
		
		model.setGrid(testGrid);
		model.humanTurn(3, 4);
		model.computerTurn();	
	}
	
	@Test
	void testHoriVertMove() {
		ReversiModel model = new ReversiModel();
		
		model.computerTurn();

		char[][] testGrid = new char[8][8];
		testGrid[7][3] = 'b';
		testGrid[5][3] = 'w';
		testGrid[4][3] = 'w';
		testGrid[2][3] = 'w';
		testGrid[1][3] = 'w';
		testGrid[0][3] = 'b';

		model.setGrid(testGrid);
		model.humanTurn(6, 3);
		model.computerTurn();
		
		testGrid = new char[8][8];
		testGrid[3][0] = 'b';
		testGrid[3][1] = 'b';
		testGrid[3][2] = 'w';
		testGrid[3][3] = 'w';
		testGrid[3][5] = 'w';
		testGrid[3][7] = 'b';
		
		model.setGrid(testGrid);
		model.humanTurn(6, 3);
		model.computerTurn();	
	}
	
	
	
	
	

}
