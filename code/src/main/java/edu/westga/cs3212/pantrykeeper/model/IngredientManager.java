package edu.westga.cs3212.pantrykeeper.model;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Class to define a IngredientManager object.
 * This is a wrapper for a list of ingredients.
 * 
 * @author Steven Kight
 * @version Spring 2023
 *
 */
public class IngredientManager {

	private ArrayList<Ingredient> ingredients;

	private String username;
	private String recipe;

	/**
	 * Loads all ingredients in the given recipe for given user into class.
	 * 
	 * @param recipe The name of the recipe to retreive ingredients for.
	 */
	public IngredientManager(String recipe) {
		this.recipe = recipe;
		this.username = LoginManager.getUsername();
		this.ingredients = new ArrayList<Ingredient>();
		
		this.loadAllIngredients();
	}
	
	/**
	 * Loads all ingredients in pantry for given user into class.
	 * 
	 * @param username The username of the user logged in.
	 */
	public IngredientManager() {
		this(null);
	}

	/**
	 * returns the list of ingredients for the current user.
	 * 
	 * @return the list of ingredients.
	 */
	public ArrayList<Ingredient> getIngredients() {
		return this.ingredients;
	}

	private void loadAllIngredients() {
		this.ingredients.clear();
		
		List<Ingredient> ingredientsResponse = new ArrayList<Ingredient>();
		if (this.recipe == null) {
			ingredientsResponse = ConnectionManager.loadAllUserIngredients();
		}
		else { // TODO: Move to server
			String query = Utilities.SQLConstants.SELECT_INGREDIENTS_FOR_USER_RECIPE;
			query = String.format(query, LoginManager.getUsername(), this.recipe);
			try {
				ArrayList<Object[]> rows = ConnectionManager.retreiveDataSQL(query);
				
				for(Object[] row : rows) {
					String name = (String) row[0];
					int quantity = (int) row[1];
					String measurementAbbrev = (String) row[2];
					
					ingredientsResponse.add(new Ingredient(name, quantity, Measurement.of(measurementAbbrev)));
				}
			} catch (SQLException e) {
				ingredientsResponse = new ArrayList<Ingredient>();
			}
		}
		
		this.ingredients.addAll(ingredientsResponse);
	}

	/**
	 * Adds a new ingredient to the user.
	 * 
	 * @pre none
	 * @post ingredients.size() = @pre ingredients.size() + 1
	 * 
	 * @param newIngredient The ingredient to add for the user.
	 * @return true (as specified by {@link java.util.Collection#add()
	 *         Collection.add})
	 */
	public boolean addIngredient(Ingredient newIngredient) { //TODO: If recipe name is given, add ingredients for that recipe of the user

		if (newIngredient == null) {
			throw new NullPointerException("New ingredient cannot be null.");
		}

		if (doesIngredientExist(newIngredient)) {
			return false;
		}
		
		if (this.recipe == null) {

			if (ConnectionManager.addIngredient(newIngredient)) {
				this.loadAllIngredients();
				return true;
			}
			return false;
		}
		else { // TODO: Move to server
			String query = Utilities.SQLConstants.INSERT_INGREDIENTS_FOR_RECIPE;
			query = String.format(query, newIngredient.getName(), newIngredient.getQuantity(), 
					newIngredient.getIngredientMeasurementType().getAbbrev(), 
					LoginManager.getUsername(), this.recipe);
			
			try {
				return ConnectionManager.alterDataSQL(query);
			} catch (SQLException e) {
				return false;
			}
		}
	}

	/**
	 * Checks if an item exists in the database
	 * 
	 * @param ingredient the ingredient to check
	 * @return boolean true if it exists false if not
	 */
	public boolean doesIngredientExist(Ingredient ingredient) {
		return ConnectionManager.doesIngredientExist(ingredient);
	}

	/**
	 * Removes an ingredient to the user.
	 * 
	 * @pre none
	 * @post ingredients.size() = @pre ingredients.size() - 1
	 * 
	 * @param removeIngredient The ingredient to remove for the user.
	 * @return true if this list contained the specified element
	 * @throws SQLException
	 */
	public boolean removeIngredient(Ingredient removeIngredient) throws SQLException {

		if (removeIngredient == null) {
			return false;
		}

		String query = ""; // TODO: Move to server
		if (this.recipe == null) {
			query = Utilities.SQLConstants.REMOVE_INGREDIENTS_FOR_USER;
			query = String.format(query, removeIngredient.getName(), removeIngredient.getQuantity(),
					removeIngredient.getIngredientMeasurementType().getAbbrev(), this.username);
		}
		else {
			query = Utilities.SQLConstants.REMOVE_INGREDIENTS_FOR_RECIPE;
			query = String.format(query, removeIngredient.getName(), removeIngredient.getQuantity(), 
					removeIngredient.getIngredientMeasurementType().getAbbrev(), 
					LoginManager.getUsername(), this.recipe);
			
			try {
				return ConnectionManager.alterDataSQL(query);
			} catch (SQLException e) {
				return false;
			}
		}
		
		boolean remove = ConnectionManager.alterDataSQL(query);;

		this.loadAllIngredients();
		return remove;
	}

}
