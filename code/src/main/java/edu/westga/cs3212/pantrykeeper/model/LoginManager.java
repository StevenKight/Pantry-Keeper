package edu.westga.cs3212.pantrykeeper.model;

import java.sql.SQLException;

/**
 * Login manager that handles the login system and giving feedback to view.
 * 
 * @author Steven Kight
 * @version Fall 2022
 */
public class LoginManager {

	private static String username;

	/**
	 * Gets the user-name of the user.
	 * 
	 * @return The users user-name.
	 */
	public static String getUsername() {
		return username;
	}

	/**
	 * Check whether the user-name and password given are correct.
	 * 
	 * @param inputedUsername The user-name to verify.
	 * @param inputedPassword The password given to check.
	 * @return true if the user-name and password are valid or false otherwise.
	 * @throws IllegalArgumentException
	 */
	public static boolean authorizeUser(String inputedUsername, String inputedPassword) {
		if (inputedUsername == null || inputedPassword == null) {
			throw new IllegalArgumentException("Username and password cannot be null");
		}
		if (ConnectionManager.authorize(inputedUsername, inputedPassword)) {
			username = inputedUsername;
			return true;
		}
		return false;
	}

	/**
	 * Creates a username and password if the username does not already exist
	 * 
	 * @precondition username does not already exist in the database or be blank
	 * @postcondition username and password are inserted in the database
	 * 
	 * @param inputedUsername The username given by the user.
	 * @param inputedPassword The password given by the user.
	 * 
	 * @return boolean true if added, false if not
	 */
	public static boolean createAccount(String inputedUsername, String inputedPassword) throws SQLException {
		if (inputedUsername.isBlank() || inputedPassword.isBlank()) {
			return false;
		}
//
//		String account = Utilities.SQLConstants.INSERT_USER;
//		account = String.format(account, inputedUsername, inputedPassword);


		if (containsUsername(inputedUsername)) {
			return false;
		}


		return ConnectionManager.insertUser(inputedUsername, inputedPassword);
		
//
//		ConnectionManager.alterDataSQL(account);
//		return true;
	}

	/**
	 * Checks the database for a given user. If the statement returns rows, there is
	 * a user that exists with this username
	 * 
	 * @precondition username != null
	 * @postcondition none
	 * 
	 * @param username The username to check for existance of.
	 * 
	 * @return boolean true if exists, false if not
	 */
	public static boolean containsUsername(String username) throws SQLException {

<<<<<<< HEAD
		return ConnectionManager.checkIfUserExists(username);
=======
		String check = Utilities.SQLConstants.SELECT_SPECIFIC_USER;
		check = String.format(check, username);

		if (!ConnectionManager.retreiveDataSQL(check).isEmpty()) {
			return true;
		}

		return false;
>>>>>>> main
	}

	/**
	 * Logs the user out and removes all data.
	 * 
	 * @postcondition username = ""
	 */
	public static void loggout() {
		username = "";
	}
}
