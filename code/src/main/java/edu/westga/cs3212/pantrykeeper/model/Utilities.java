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
	}

	/**
	 * All SQL statements TODO use sql builder instead
	 * 
	 * @author Gavin Coppola
	 * @version Spring 2023
	 */
	public static final class SQLConstants {

		public static final String DATABASE_DB = "PantryKeeper.db";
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
		public static final String BLANK_OR_EMPTY_INGREDIENT_INGREDIENT_TYPE = "Ingredient type cannot be empty or null";
	}
}
