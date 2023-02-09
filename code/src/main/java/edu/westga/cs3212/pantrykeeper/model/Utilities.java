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
		public static final String SELECT_SPECIFIC_USER = null;
		public static final String INSERT_USER = null;
		public static final String SELECT_ALL_USERS = null;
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

	}
}
