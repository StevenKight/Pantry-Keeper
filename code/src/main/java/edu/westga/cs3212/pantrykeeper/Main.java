package edu.westga.cs3212.pantrykeeper;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;


/**
 * Main class for Pantry Keeper application
 * 
 * @author Team 3
 * @version Spring 2023
 *
 */
public class Main {

	/**
	 * Main method for main class
	 * 
	 * @param args args for main method
	 */
	public static void main(String[] args) {
		
		try {
			ArrayList<Object[]> response = ConnectionManager.retreiveDataSQL("SELECT userPassword FROM Users");
			
			System.out.println(response.size() + " rows");
			for (Object[] row : response) {
				for (Object value : row) {
					System.out.println(value);
				}
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
