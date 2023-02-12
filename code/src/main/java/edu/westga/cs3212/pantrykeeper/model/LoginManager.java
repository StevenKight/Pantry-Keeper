package edu.westga.cs3212.pantrykeeper.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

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

//		String authorize = Utilities.SQLConstants.SELECT_ALL_USERS.replace("user", inputedUsername)
//				.replace("password", inputedPassword);

		for (Object object : ConnectionManager.retreiveDataSQL(Utilities.SQLConstants.SELECT_ALL_USERS)) {
			// make sure user is there and then check to see if password matches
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

		String account = Utilities.SQLConstants.INSERT_USER.replace("user", inputedUsername).replace("password",
				inputedPassword);

		if (containsUsername(inputedUsername)) {
			return false;
		}

		try (Connection connection = connectDatabase();
				PreparedStatement stmt = connection.prepareStatement(Utilities.SQLConstants.INSERT_USER);) {

			stmt.setString(1, inputedUsername);
			stmt.setString(2, inputedPassword);
			stmt.executeUpdate();
		}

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

		String check = Utilities.SQLConstants.SELECT_SPECIFIC_USER.replace("user", username);

		if (!ConnectionManager.retreiveDataSQL(check).isEmpty()) {
			return true;
		}
//		try (Connection connection = connectDatabase();
//				PreparedStatement stmt = connection.prepareStatement(Utilities.SQLConstants.SELECT_SPECIFIC_USER);) {
//			stmt.setString(1, username);
//			ResultSet rs = stmt.executeQuery();
//
//			if (rs.next()) {
//				return true;
//			}
//		}
		return false;
	}

	/**
	 * Logs the user out and removes all data.
	 */
	public static void loggout() {
		username = "";
	}
}
