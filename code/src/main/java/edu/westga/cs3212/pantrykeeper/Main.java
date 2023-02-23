package edu.westga.cs3212.pantrykeeper;

import java.io.IOException;

import edu.westga.cs3212.pantrykeeper.model.Utilities;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Main class for Pantry Keeper application
 * 
 * @author Team 3
 * @version Spring 2023
 *
 */
public class Main extends Application {


	private static final String WINDOW_TITLE = "Pantry Keeper";
	private static final String GUI_FXML = "view/CreateAccountPage.fxml";

	/**
	 * Main method for main class
	 * 
	 * @param args arguments for main method
	 */
	public static void main(String[] args) {
		launch(args);
	}


	@Override
	public void start(Stage primaryStage) {
		try {

			Parent root = FXMLLoader.load(getClass().getResource(Utilities.AppConstants.LOGIN_FXML));
			Scene scene = new Scene(root);
			primaryStage.setScene(scene);
			primaryStage.setTitle(WINDOW_TITLE);
			primaryStage.show();
		} catch (IllegalStateException | IOException anException) {
			 anException.printStackTrace();
		}
	}
}
