package edu.westga.cs3212.pantrykeeper;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.IngredientManager;
import edu.westga.cs3212.pantrykeeper.model.Measurement;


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
			
			addUser();
			
			IngredientManager.loadUser("Steven");
			printUsersIngredients();
			
			Ingredient testIngredient = new Ingredient("Salsa", 2, Measurement.QUANTITY);
			Ingredient testIngredient2 = new Ingredient("Salsa", 3, Measurement.QUANTITY);
			IngredientManager.addIngredient(testIngredient);
			IngredientManager.addIngredient(testIngredient2);
			printUsersIngredients();
			
			IngredientManager.removeIngredient(testIngredient);
			printUsersIngredients();
			
			removeUser();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	private static void printUsersIngredients() {
		System.out.print("Ingredients: " + IngredientManager.getIngredients().size());
		for (Ingredient testIngredient : IngredientManager.getIngredients()) {
			System.out.print(" - " + testIngredient.getName());
		}
		System.out.println();
	}

	/*
	 * Example of adding information to database.
	 */
	private static boolean addUser() throws SQLException {

		String query = "INSERT INTO Users(username, userPassword) Values (\"Steven\", \"Kight\")";
		boolean added = ConnectionManager.alterDataSQL(query);
		if (added) {
			System.out.println("Account Added");
			return true;
		}
		else {
			System.out.println("Invalid Account");
		}
		
		return false;
	}
	
	/*
	 * Example of deleting information to database.
	 */
	private static boolean removeUser() throws SQLException {
		
		String query = "DELETE FROM Users WHERE username = \"Steven\" AND userPassword = \"Kight\";";
		boolean removed = ConnectionManager.alterDataSQL(query);
		if (removed) {
			System.out.println("Account Removed");
			return true;
		}
		else {
			System.out.println("Invalid Account");
		}
		
		return false;
	}
}
