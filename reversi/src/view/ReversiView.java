/**
 * @author Luke Zeman
 * @author Achilles Soto
 * Assignment: CSC 335 Project 5
 * File: ReversiView.java
 * Date: 11/10/2025
 * 
 * Description: This class represents the view in the MVC design. The methods in
 * 				this file control what the user sees, using JavaFX to create a
 * 				UI for the game. It also handles action events to progress the game.
 */

package view;

import java.io.File;
import java.util.Observable;
import java.util.Observer;
import controller.ReversiController;
import model.ReversiModel;
import board.ReversiBoard;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;

/**
 * This class controls the view of the Reversi game using JavaFX. It defines
 * methods to initialize the game board, update the display based on the game state,
 * and handle user interactions.
 */
public class ReversiView extends Application implements Observer{
	private ReversiController control;
	private ReversiModel model;
	private StackPane[][] stackPanes = new StackPane[8][8];
	private GridPane gridPane;
	private Label score = new Label();
	private File file = new File("save_game.dat");

	/**
	 * Start method for JavaFX application. It calls the board's loadGame in
	 * case a previous game was saved, then starts a new game with the loaded board.
	 */
	@Override
	public void start(Stage stage) throws Exception {
		ReversiBoard loadedBoard = ReversiBoard.loadGame();
		startNewGame(stage, loadedBoard);

	}
	
	/**
	 * This helper method starts a new game, initializing the mode and controller.
	 * It sets up the JavaFX components including the menu ba	r, grid pane, and score label.
	 * It also handles if the model should be initialized with a loaded board or a new board.
	 * 
	 * @param stage -- the JavaFX stage
	 * @param loadedBoard -- a loaded board from save_game.dat
	 */
	private void startNewGame(Stage stage, ReversiBoard loadedBoard) {
		if (loadedBoard != null) {
			model = new ReversiModel(loadedBoard);
		} else {
			model = new ReversiModel();
		}
		
		control = new ReversiController(model);
		model.addObserver(this);
		
		BorderPane borderPane = new BorderPane();
		
		gridPane = new GridPane();
		initializeGrid();
		
		MenuBar menuBar = new MenuBar();
		initializeMenu(menuBar);
		
		// When the user clicks "New Game"
		menuBar.getMenus().getFirst().getItems().getFirst().setOnAction(event -> {
			if (file.exists()) {
				file.delete();
			}
			startNewGame(stage, null);
		});
		score.setText("White " + control.getWhiteCount() + " - " + "Black " + control.getBlackCount());
		score.setFont(Font.font("System", 15));
		
		borderPane.setTop(menuBar);
		borderPane.setCenter(gridPane);
		borderPane.setBottom(score);
		BorderPane.setAlignment(score, Pos.CENTER);
		
		Scene scene = new Scene(borderPane, 376, 450);
		stage.setScene(scene);
		stage.setTitle("Reversi");
		stage.show();
		
		// If the user closes the window, save the game if it's not over.
		stage.setOnCloseRequest(event -> {
			if (!control.isGameOver()) {
				control.getBoard().saveGame();
			}
		});
	}
	
	/**
	 * Initializes the grid pane for the Reversi board. It creates an 8x8 grid of StackPanes,
	 * each containing a Circle to represent the pieces. The grid is styled with a green background
	 * and grid lines are made visible.
	 */
	private void initializeGrid() {
		gridPane.setGridLinesVisible(true);
		
		for (int row = 0; row < 8; row++) {
		    for (int col = 0; col < 8; col++) {
		        StackPane cell = new StackPane();
		        cell.setPrefSize(45, 45);
		        
		        Circle circle = new Circle(20, Color.TRANSPARENT);
		        circle.setStroke(Color.TRANSPARENT);
		        cell.getChildren().add(circle);
		        cell.setPadding(new Insets(2, 2, 2, 2));
		        gridPane.add(cell, col, row);
		        stackPanes[row][col] = cell;
		    }
		}

		gridPane.setPadding(new Insets(8, 8, 8, 8));
		
		gridPane.setBackground(
			new Background(
				new BackgroundFill(
					Color.GREEN,
					CornerRadii.EMPTY,
					Insets.EMPTY
				)
			)
		);
		
		updateBoard(control.getGrid());
	}
	
	/**
	 * Updates the board display based on the current game state. It iterates through the
	 * game grid and updates the color of each Circle in the StackPanes according to the
	 * piece present, white for 'w', black for 'b', and transparent with a white stroke for 
	 * valid moves '*'.
	 * 
	 * @param grid -- the game grid
	 */
	private void updateBoard(char[][] grid) {
		for (int row = 0; row < grid.length; row++) {
			for (int col = 0; col < grid[row].length; col++) {
				Circle circle = (Circle) stackPanes[row][col].getChildren().getFirst();
				switch (grid[row][col]) {
					case 'w':
						circle.setFill(Color.WHITE);
						circle.setStroke(Color.TRANSPARENT);
						stackPanes[row][col].setOnMouseClicked(null);
						break;
					case 'b':
						circle.setFill(Color.BLACK);
						circle.setStroke(Color.TRANSPARENT);
						stackPanes[row][col].setOnMouseClicked(null);
						break;
					case '*':
						circle.setFill(Color.TRANSPARENT);
						circle.setStroke(Color.WHITE);
						int r = row;
						int c = col;
						stackPanes[row][col].setOnMouseClicked(event -> {						
							control.humanTurn(c, r);
						});
						break;
					default:
						circle.setFill(Color.TRANSPARENT);
						circle.setStroke(Color.TRANSPARENT);
						stackPanes[row][col].setOnMouseClicked(null);
				}
			}
		}
		
		score.setText("White " + control.getWhiteCount() + " - " + "Black " + control.getBlackCount());
	}
	
	/**
	 * Initializes the menu bar with a "File" menu containing a "New Game" menu item.
	 * 
	 * @param menuBar -- the MenuBar object to initialize
	 */
	private void initializeMenu(MenuBar menuBar) {
		Menu menu = new Menu("File");
		MenuItem menuItem = new MenuItem("New Game");
		menu.getItems().add(menuItem);
		menuBar.getMenus().add(menu);
		
	}
	
	/**
	 * This method is called whenever the observed object is changed. It updates the board display
	 * based on the new game state and checks if the game is over to display the appropriate alert.
	 * If the game is not over and it's the computer's turn, it triggers the computer.
	 * 
	 * @param o -- the observable object
	 * @param arg -- expected ReversiBoard passed by notifyObservers
	 */
	@Override
	public void update(Observable o, Object arg) {
		ReversiBoard board = (ReversiBoard) arg;
		updateBoard(board.getBoard());
		
		
		char turn = control.getPlayerTurn();
		
		// Game is not over
		if (!control.isGameOver()) {	
			
			if (turn == 'b') {
				control.computerTurn();
			}
		}
		
		// If game is over
		else {			
			// White has more pieces
			if (control.getBlackCount() < control.getWhiteCount()) {
				Alert a = new Alert(Alert.AlertType.INFORMATION);
				a.setTitle("GAME OVER");
				a.setHeaderText("Winner: White");
				a.setContentText("White wins!");
				a.showAndWait();
			}
			
			// Black has more pieces
			else if (control.getBlackCount() > control.getWhiteCount()) {
				Alert a = new Alert(Alert.AlertType.INFORMATION);
				a.setTitle("GAME OVER");
				a.setHeaderText("Winner: Black");
				a.setContentText("Black wins!");
				a.showAndWait();
			}
			
			// Tie
			else if (control.getBlackCount() == control.getWhiteCount()) {
				Alert a = new Alert(Alert.AlertType.INFORMATION);
				a.setTitle("GAME OVER");
				a.setHeaderText("TIE");
				a.setContentText("The game ended in a tie!");
				a.showAndWait();
			}
			
			if (file.exists()) {
				file.delete();
			}
			
		}
		
	}
	
}