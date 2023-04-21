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

		List<Recipe> response = ConnectionManager.loadAllUserRecipes();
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

	/**
	 * Add a new recipe to the users list.
	 * 
	 * @precondition recipe != null
	 * 
	 * @postcondition this.recipes.contains(recipe)
	 * 
	 * @param recipe the recipe to add to the users list.
	 * 
	 * @return true if the item was added
	 */
	public boolean addRecipe(Recipe recipe) {
		if (recipe == null) {
			throw new IllegalArgumentException("Recipe cannot be null");
		}

		if (this.findRecipe(recipe.getRecipeName()) != null) {
			return false;
		}

		this.recipes.add(recipe);
		return ConnectionManager.addRecipeForUser(LoginManager.getUsername(), recipe);
	}

	/**
	 * Remove a recipe to the users list.
	 * 
	 * @precondition recipe != null
	 * 
	 * @postcondition !this.recipes.contains(recipe)
	 * 
	 * @param recipe the recipe to remove from the users list.
	 * 
	 * @return true if the item was remove
	 */
	public boolean removeRecipe(Recipe recipe) {
		if (recipe == null) {
			throw new IllegalArgumentException("Recipe cannot be null");
		}

		Recipe foundRecipe = this.findRecipe(recipe.getRecipeName());
		if (foundRecipe != null) {
			this.recipes.remove(foundRecipe);
			return ConnectionManager.removeRecipeForUser(foundRecipe);
		}

		return false;
	}

	/**
	 * Finds a recipe matching the name of the given recipe. Ignores case
	 * 
	 * @param recipeName The recipe to find
	 * @return the recipe by that name or null if none
	 */
	public Recipe findRecipe(String recipeName) {
		for (Recipe current : this.recipes) {
			if (current.getRecipeName().equalsIgnoreCase(recipeName)) {
				return current;
			}
		}

		return null;
	}
}
