package edu.westga.cs3212.pantrykeeper.model;

/**
 * The Utilities class
 * 
 * @author Garrett Brenner, Gavin Coppola, Steven Kight
 * @version Spring 2023
 *
 */
public class Utilities {
	/**
	 * All App fxml constants
	 * 
	 * @author Gavin Coppola
	 * @version Spring 2023
	 */
	public static final class AppConstants {

		public static final String PASSWORD_REQUIREMENTS_REGEX = "((?=.*\\d)(?=.*[a-z])(?=.*[A-Z]).{8,12})";
		public static final String LOGIN_FXML = "view/Login.fxml";
		public static final String MAIN_GUI_FXML = "../view/MainPage.fxml";
		public static final String CREATE_ACCOUNT_FXML = "../view/CreateAccountPage.fxml";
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
		public static final String SELECT_INGREDIENTS_FOR_USER = "SELECT ingredientName, quantity, ingredientType FROM Ingredients WHERE username = \"%s\"";
		public static final String INSERT_INGREDIENTS_FOR_USER = "INSERT INTO Ingredients(ingredientName, quantity, ingredientType, username) VALUES (\"%1$s\",%2$s,\"%3$s\",\"%4$s\")";
		public static final String REMOVE_INGREDIENTS_FOR_USER = "DELETE FROM Ingredients WHERE ingredientName=\"%1$s\" AND quantity=%2$s AND ingredientType=\"%3$s\" AND username=\"%4$s\"";
		public static final String RESET_INGREDIENTS_SEQUENCE = "UPDATE SQLITE_SEQUENCE SET SEQ=0 WHERE NAME='Ingredients'";
		public static final String DELETE_TEST_INGREDIENTS = "DELETE FROM Ingredients WHERE username=\"Test\"";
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
