package edu.westga.cs3212.pantrykeeper.model;

import java.util.ArrayList;
import java.util.List;

/**
 * The Class RecipeManager.
 * 
 * @author Steven Kight
 * @version Spring 2023
 */
public class RecipeManager {

	private ArrayList<Recipe> recipes;

	/**
	 * Instantiates a new recipe manager.
	 */
	public RecipeManager() {
		this.recipes = new ArrayList<Recipe>();

		this.loadAllRecipes();
	}

	/**
	 * Gets the recipes.
	 *
	 * @return the recipes
	 */
	public ArrayList<Recipe> getRecipes() {
		return this.recipes;
	}

	private void loadAllRecipes() {
		this.recipes.clear();

		List<Recipe> response = ConnectionManager.loadAllUserRecipes(LoginManager.getUsername());
		this.recipes.addAll(response);
	}

	/**
	 * Load makability.
	 *
	 * @param pantry the pantry
	 */
	public void loadMakability(IngredientManager pantry) {
		for (Recipe current : this.recipes) {
			current.checkMakable(pantry);
		}
	}
}
