package edu.westga.cs3212.pantrykeeper.model;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Class to define a IngredientManager object. This is a wrapper for a list of
 * ingredients.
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
	 * @param username the username
	 * @param recipe   The name of the recipe to retrieve ingredients for.
	 */
	public IngredientManager(String username, String recipe) {
		this.username = username;
		this.recipe = recipe;
		this.ingredients = new ArrayList<Ingredient>();

		this.loadAllIngredients();
	}

	/**
	 * Loads all ingredients in pantry for given user into class.
	 * 
	 * @param username the username
	 */
	public IngredientManager(String username) {
		this(username, null);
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
			ingredientsResponse = ConnectionManager.loadAllUserIngredients(this.username);
		} else {
			ingredientsResponse = ConnectionManager.loadAllRecipeIngredients(this.username, this.recipe);
		}

		this.ingredients.addAll(ingredientsResponse);
	}

	/**
	 * Adds a new ingredient to the user.
	 * 
	 * @precondition none
	 * @postcondition ingredients.size() = @pre ingredients.size() + 1
	 * 
	 * @param newIngredient The ingredient to add for the user.
	 * @return true (as specified by {@link java.util.Collection#add()
	 *         Collection.add})
	 */
	public boolean addIngredient(Ingredient newIngredient) {

		if (newIngredient == null) {
			throw new NullPointerException("New ingredient cannot be null.");
		}

		if (this.doesIngredientExist(newIngredient)) {
			return false;
		}

		boolean added = false;
		if (this.recipe == null) {
			added = ConnectionManager.addUserIngredient(this.username, newIngredient);
		} else {
			added = ConnectionManager.addRecipeIngredient(this.username, newIngredient, this.recipe);
		}

		this.loadAllIngredients();
		return added;
	}

	/**
	 * Checks if an item exists in the database
	 * 
	 * @param ingredient the ingredient to check
	 * @return boolean true if it exists false if not
	 */
	public boolean doesIngredientExist(Ingredient ingredient) {
		if (this.recipe == null) {
			return ConnectionManager.doesIngredientExist(this.username, ingredient);
		} else {
			return ConnectionManager.doesRecpeIngredientExist(this.username, ingredient, this.recipe);
		}
	}

	/**
	 * Removes an ingredient to the user.
	 * 
	 * @precondition none
	 * @postcondition ingredients.size() = @pre ingredients.size() - 1
	 * 
	 * @param removeIngredient The ingredient to remove for the user.
	 * @return true if this list contained the specified element
	 * @throws SQLException
	 */
	public boolean removeIngredient(Ingredient removeIngredient) throws SQLException {

		if (removeIngredient == null) {
			return false;
		}

		boolean remove = false;
		if (this.recipe == null) {
			remove = ConnectionManager.removeUserIngredient(this.username, removeIngredient);
		} else {
			remove = ConnectionManager.removeRecipeIngredient(this.username, removeIngredient, this.recipe);
		}

		this.loadAllIngredients();
		return remove;
	}

	/**
	 * Contains.
	 *
	 * @param ingredient the ingredient
	 * @return true, if successful
	 */
	public boolean contains(Ingredient ingredient) {
		for (Ingredient current : this.ingredients) {
			boolean names = ingredient.getName().equalsIgnoreCase(current.getName());
			boolean qty = ingredient.getQuantity() <= current.getQuantity();
			boolean measurements = ingredient.getIngredientMeasurementType()
					.equals(current.getIngredientMeasurementType());

			if (names && qty && measurements) {
				return true;
			}
		}

		return false;
	}

}
