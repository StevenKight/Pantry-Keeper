package edu.westga.cs3212.pantrykeeper.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Class to define a RecipeManager object. This is a wrapper for a list of
 * recipes.
 * 
 * @author Steven Kight
 * @version Spring 2023
 *
 */
public class RecipeManager {

	private ArrayList<Recipe> recipes;

	/**
	 * Initializes a new Recipe Manager.
	 * 
	 * @precondition none
	 * @postcondition this.username == LoginManager.getUsername() &
	 *                this.recipes.contains(all user's recipes)
	 */
	public RecipeManager() {
		this.recipes = new ArrayList<Recipe>();

		this.loadAllRecipes();
	}

	/**
	 * Getter for the list of recipes.
	 * 
	 * @return The list of all a user's recipes.
	 */
	public ArrayList<Recipe> getRecipes() {
		return this.recipes;
	}

	private void loadAllRecipes() {
		this.recipes.clear();

		List<Recipe> response = ConnectionManager.loadAllUserRecipes();
		this.recipes.addAll(response);
	}

	public void loadMakability(IngredientManager pantry) {
		for (Recipe current : this.recipes) {
			current.checkMakable(pantry);
		}
	}
}
