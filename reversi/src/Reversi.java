/**
 * @author Luke Zeman
 * @author Achilles Soto
 * Assignment: CSC 335 Project 5
 * File: Reversi.java
 * Date: 11/10/2025
 * 
 * Description: This class launches the JavaFX GUI in ReversiView.java.
 */

import javafx.application.Application;
import view.ReversiView;

/**
 * This class launches the JavaFX GUI in ReversiView.java.
 */
public class Reversi {
	
	/**
	 * Main method to launch the JavaFX application.
	 * 
	 * @param args -- Command line arguments
	 */
	public static void main(String[] args) {
		Application.launch(ReversiView.class, args);

	}

}