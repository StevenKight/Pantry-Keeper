package edu.westga.cs3212.pantrykeeper.model;

import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Class to define storage of ingredients
 * for a logged in user.
 * 
 * @author Steven Kight
 * @version Spring 2023
 *
 */
public class IngredientManager {
	
	private static ArrayList<Ingredient> ingredients;
	
	private static String username;
	
	/**
	 * returns the list of ingredients for the current user.
	 * 
	 * @return the list of ingredients.
	 */
	public static ArrayList<Ingredient> getIngredients() {
		return ingredients;
	}
	
	/**
	 * Clears user data for logout.
	 */
	public static void clear() {
		username = "";
		ingredients = new ArrayList<Ingredient>();
	}
	
	/**
	 * Loads ingredients for a given user.
	 * 
	 * @param username The username of the user to load.
	 * @return The list of ingredients for the user.
	 */
	public static ArrayList<Ingredient> loadUser(String loadUser) {
		username = loadUser;
		loadAllIngredients();
		
		return ingredients;
	}
	
	private static void loadAllIngredients() {
		String query = String.format(Utilities.SQLConstants.SELECT_INGREDIENTS_FOR_USER, username);
		
		ingredients = new ArrayList<Ingredient>();
		
		try {
			ArrayList<Object[]> rows = ConnectionManager.retreiveDataSQL(String.format(query, username));
			formatIngredients(rows);
		} catch (SQLException e) {
			// TODO Give error message
			return;
		}
	}
	
	// TODO Modify to new server response format
	private static void formatIngredients(ArrayList<Object[]> rows) {
		
		for (Object[] row : rows) {
			String name = (String) row[0];
			int quantity = (int) row[1];
			String abbrev = (String) row[2];
			
			Measurement measure = loadMeasurement(abbrev);
			
			ingredients.add(new Ingredient(name, quantity, measure));
		}
		
	}

	private static Measurement loadMeasurement(String abbrev) {
		for (Measurement measure : Measurement.values()) {
			if (measure.getAbbrev().equals(abbrev)) {
				return measure;
			}
		}
		return null;
	}
	
	/**
	 * Adds a new ingredient to the user.
	 * 
	 * @pre none
	 * @post ingredients.size() = @pre ingredients.size() + 1
	 * 
	 * @param newIngredient The ingredient to add for the user.
	 * @return true (as specified by {@link java.util.Collection#add() Collection.add})
	 */
	public static boolean addIngredient(Ingredient newIngredient) {
		
		if (newIngredient == null) {
			throw new NullPointerException("New ingredient cannot be null.");
		}
		
		String query = Utilities.SQLConstants.INSERT_INGREDIENTS_FOR_USER;
		query = String.format(query, newIngredient.getName(), newIngredient.getQuantity(), 
				newIngredient.getIngredientMeasurementType().getAbbrev(), username);
		
		try {
			ConnectionManager.alterDataSQL(query);
			return ingredients.add(newIngredient);
		} catch (SQLException e) {
			// TODO Give error message
			return false;
		}
	}
	
	/**
	 * Removes an ingredient to the user.
	 * 
	 * @pre none
	 * @post ingredients.size() = @pre ingredients.size() - 1
	 * 
	 * @param removeIngredient The ingredient to remove for the user.
	 * @return true if this list contained the specified element
	 */
	public static boolean removeIngredient(Ingredient removeIngredient) {
		
		if (removeIngredient == null) {
			return false;
		}
		
		String query = Utilities.SQLConstants.REMOVE_INGREDIENTS_FOR_USER;
		query = String.format(query, removeIngredient.getName(), removeIngredient.getQuantity(), 
						removeIngredient.getIngredientMeasurementType().getAbbrev(), username);
		
		try {
			ConnectionManager.alterDataSQL(query);
			resetSequencing();
			return ingredients.remove(removeIngredient);
		} catch (SQLException e) {
			// TODO Give error message
			return false;
		}
	}
	
	private static void resetSequencing() {
		String query = Utilities.SQLConstants.RESET_INGREDIENTS_SEQUENCE;
		
		try {
			ConnectionManager.alterDataSQL(query);
		} catch (SQLException e) {
			// TODO Give error message
			return;
		}
	}

}
