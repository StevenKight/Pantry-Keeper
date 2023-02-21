package edu.westga.cs3212.pantrykeeper.model;

import java.sql.SQLException;
import java.util.HashMap;

import com.google.gson.Gson;

import edu.westga.cs3212.pantrykeeper.client.AuthorizationRequest;
import edu.westga.cs3212.pantrykeeper.client.Response;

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
	public static String createAuthorization(String inputedUsername, String inputedPassword) throws SQLException {

		if (inputedUsername == null || inputedPassword == null) {
			throw new IllegalArgumentException("Username and password cannot be null");
		}

		HashMap<String, String> credentials = new HashMap<String, String>();
		credentials.put("username", inputedUsername);
		credentials.put("password", inputedPassword);

		AuthorizationRequest content = new AuthorizationRequest();
		content.setType("authorize");
		content.setUser(inputedUsername);
		content.setPassword(inputedPassword);
		Gson gson = new Gson();
		String json = gson.toJson(content);
		return json;
//		for (Object object : ConnectionManager.retreiveDataSQL(Utilities.SQLConstants.SELECT_ALL_USERS)) {
//			String usernamePassword = String.valueOf(object);
//			String[] array = usernamePassword.split("");
//			if (array[0].equals(inputedUsername) && array[1].equals(inputedPassword)) {
//				return true;
//			}
//		}
	}

	/**
	 * Returns true or false based on the authorization of the user
	 * 
	 * @param json json of authorization
	 * @return boolean true if authorized false if not
	 */
	public static boolean isAuthorized(String json) {
		Gson gson = new Gson();
		Response response = gson.fromJson(json, Response.class);

		if (response.getCode().equals("200")) {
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

		String check = Utilities.SQLConstants.SELECT_SPECIFIC_USER.replace("user", username);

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
