package edu.westga.cs3212.pantrykeeper.model;

import java.sql.Connection;
import java.sql.DriverManager;


public class BaseManager {

	/**
	 * Connect to a sample database
	 * 
	 * @return Connection to database
	 */
	public static Connection connectDatabase() {

		String databaseFile = System.getProperty("user.dir") + "/resources/sqlite/" + Utilities.SQLConstants.DATABASE_DB;

		Connection connection = null;

		try {
			connection = DriverManager.getConnection("jdbc:sqlite:/" + databaseFile);
		} catch (Exception exception) {
			System.err.println(exception.getClass().getName() + ": " + exception.getMessage());
			System.exit(0);
		}

		return connection;
	}
}
