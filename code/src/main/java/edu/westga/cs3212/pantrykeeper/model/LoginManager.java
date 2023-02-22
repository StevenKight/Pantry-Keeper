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
	 * @throws SQLException
	 */
	public static boolean authorize(String inputedUsername, String inputedPassword) throws SQLException {

		if (inputedUsername == null || inputedPassword == null) {
			return false;
		}

        for (Object[] object : ConnectionManager.retreiveDataSQL(Utilities.SQLConstants.SELECT_ALL_USERS)) {
            String username = (String) object[0];
            String password = (String) object[1];
            if (username.equals(inputedUsername) && password.equals(inputedPassword)) {
				return true;
			}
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

        String account = Utilities.SQLConstants.INSERT_USER;
        account = String.format(account, inputedUsername, inputedPassword);

		if (containsUsername(inputedUsername)) {
			return false;
		}

		ConnectionManager.alterDataSQL(account);
		return true;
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

        String check = Utilities.SQLConstants.SELECT_SPECIFIC_USER;
        check = String.format(check, username);

		if (!ConnectionManager.retreiveDataSQL(check).isEmpty()) {
			return true;
		}

		return false;
	}

	/**
	 * Logs the user out and removes all data.
	 */
	public static void loggout() {
		username = "";
	}
}
