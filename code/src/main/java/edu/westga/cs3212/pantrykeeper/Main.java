package edu.westga.cs3212.pantrykeeper;

import java.io.IOException;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.IOException;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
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

	/*
	 * Example of adding information to database.
	 */
	private static boolean addUser() throws SQLException {

		System.out.println();
		Scanner scnr = new Scanner(System.in);

		System.out.print("Input Username space Password: ");
		String username = scnr.next();
		String password = scnr.next();
		System.out.println();

		boolean added = ConnectionManager.alterDataSQL(
				"INSERT INTO Users(username, userPassword) Values (\"" + username + "\", \"" + password + "\")");
		if (added) {
			System.out.println("Account Added");

			System.out.println(ConnectionManager.retreiveDataSQL(Utilities.SQLConstants.SELECT_ALL_USERS));
			return true;
		} else {
			System.out.println("Invalid Account");
		}

		return false;
	}

	/**
	 * Launches the application
	 * 
	 * @pre none
	 * @post none
	 * 
	 * @param args not used
	 * @throws SQLException
	 */
	public static void main(String[] args) throws SQLException {
		launch(args);
	}
//
//		try {
//
//			printAllUsers();
//
//			if (addUser()) {
//				printAllUsers();
//
//			}
//
//			if (removeUser()) {
//				printAllUsers();
//			}
//
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//
//	}
//
//	/*
//	 * Example of adding information to database.
//	 */
//	private static boolean addUser() throws SQLException {
//
//		System.out.println();
//		Scanner scnr = new Scanner(System.in);
//
//		System.out.print("Input Username space Password: ");
//		String username = scnr.next();
//		String password = scnr.next();
//		System.out.println();
//
//		boolean added = ConnectionManager.alterDataSQL(
//				"INSERT INTO Users(username, userPassword) Values (\"" + username + "\", \"" + password + "\")");
//		if (added) {
//			System.out.println("Account Added");
//			
//			System.out.println(ConnectionManager.retreiveDataSQL(Utilities.SQLConstants.SELECT_ALL_USERS));
//			return true;
//		} else {
//			System.out.println("Invalid Account");
//		}
//
//		return false;
//	}
//
//	/*
//	 * Example of deleting information to database.
//	 */
//	private static boolean removeUser() throws SQLException {
//
//		System.out.println();
//		Scanner scnr = new Scanner(System.in);
//
//		System.out.print("Input Username space Password: ");
//		String username = scnr.next();
//		String password = scnr.next();
//		System.out.println();
//
//		boolean added = ConnectionManager.alterDataSQL(
//				"DELETE FROM Users WHERE username = \"" + username + "\" AND userPassword = \"" + password + "\";");
//		if (added) {
//			System.out.println("Account Removed");
//			return true;
//		} else {
//			System.out.println("Invalid Account");
//		}
//
//		return false;
//	}
//
//	/*
//	 * Example of getting information to database.
//	 */
//	private static void printAllUsers() throws SQLException {
//
//		// Data comes back as an ArrayList of rows with each row being an array of
//		// Objects
//		ArrayList<Object[]> response = ConnectionManager.retreiveDataSQL("SELECT * FROM Users");
//
//		System.out.println(response.size() + " Users");
//
//		for (Object[] row : response) {
//			for (Object value : row) {
//				System.out.print(value + " ");
//			}
//
//			System.out.println();
//		}
//	}
//

}
