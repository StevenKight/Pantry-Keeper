package edu.westga.cs3212.pantrykeeper.model;

public class Utilities {
	/**
	 * All App fxml constants
	 * 
	 * @author Gavin Coppola
	 * @version Spring 2023
	 */
	public static final class AppConstants {

		public static final String PASSWORD_REQUIREMENTS_REGEX = "((?=.*\\d)(?=.*[a-z])(?=.*[A-Z]).{8,12})";
		public static final String LOGIN_FXML = null;
	}

	/**
	 * All SQL statements TODO use sql builder instead
	 * 
	 * @author Gavin Coppola
	 * @version Spring 2023
	 */
	public static final class SQLConstants {

		public static final String DATABASE_DB = "PantryKeeper.db";
		public static final String SELECT_ALL_USERS = "SELECT * FROM Users";
		public static final String SELECT_SPECIFIC_USER = "SELECT Username FROM Users WHERE Username = user";
		public static final String SELECT_SPECIFIC_GROUP_COLLECTIBLES = "SELECT ID FROM UserGroups WHERE groupName = ? AND Username = ?";
		public static final String SELECT_SPECIFIC_COLLECTIBLE_FROM_SPECIFIC_GROUP = "SELECT ID FROM UserGroups WHERE groupName = ? AND Username = ? AND ID = ?";
		public static final String INSERT_USER = "INSERT INTO Users(username, userPassword) VALUES (user, password)";
		public static final String INSERT_GROUP = "INSERT INTO UserGroups(username, groupName) VALUES (?,?)";
		public static final String INSERT_SPECIFIC_GROUP_COLLECTIBLES = "INSERT INTO UserGroups(username, groupName, ID) VALUES (?,?,?)";
		public static final String INSERT_COLLECTIBLE = "INSERT INTO Collectible(username, collName, collCondition, collYear) VALUES (?,?,?,?)";
		public static final String DELETE_COLLECTIBLE = "DELETE FROM Collectible WHERE ID = ?";
		public static final String DELETE_COLLECTIBLE_FROM_GROUP = "DELETE FROM UserGroups WHERE ID = ? AND groupName = ? AND username = ?";
		public static final String DELETE_GROUP = "DELETE FROM UserGroups WHERE username = ? AND groupName = ?;";
		public static final String DELETE_EMPTY_GROUP = "DELETE FROM UserGroups WHERE username = ? AND groupName = ? AND ID is null;";
		public static final String UPDATE_COLLECTIBLE_GROUP = "UPDATE UserGroups SET ID = null WHERE username = ? AND groupName = ? AND ID = ?";

	}

	/**
	 * All response codes
	 * 
	 * @author Gavin Coppola
	 * @version Spring 2023
	 */

	public static final class ResponseCodes {
		public static final int AUTHORIZED = 200;
		public static final int SUCCESS = 201;
		public static final int UNAUTHORIZED = 401;
		public static final int INFO_NOT_FOUND = 404;
		public static final int SERVER_ERROR = 500;

	}

	/**
	 * All Error Messages
	 * 
	 * @author Gavin Coppola
	 * @version Spring 2023
	 */
	public static final class ExceptionMessages {

		public static final String PASSWORD_MATCH_ERROR = "Passwords do not match!";
		public static final String PASSWORD_REQUIREMENTS_ERROR = "Password does not meet requirements.";
		public static final String USERNAME_ERROR_HEADER = "Username Error";
		public static final String USERNAME_ERROR_TITLE = "Username already exists.";
		public static final String USERNAME_ERROR_MESSAGE = "Please choose a new username.";
		public static final String NULL_INGREDIENT_NAME = "Ingredient name cannot be null.";
		public static final String BLANK_OR_EMPTY_INGREDIENT_NAME = "Ingredient name cannot be empty or blank";
		public static final String QUANTITY_BELOW_ZERO = "Ingredient quantity cannot be below zero.";
		public static final String NULL_INGREDIENT_MESUMENT_TYPE = "Ingredient type cannot be null.";
	}
}
