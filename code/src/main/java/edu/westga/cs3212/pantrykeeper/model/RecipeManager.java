package edu.westga.cs3212.pantrykeeper.model;

import java.sql.SQLException;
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
	
	/*
	 * Add a new recipe to the users list.
	 * 
	 * @precondition recipe != null
	 * @postcondition this.recipes.contains(recipe)
	 * 
	 * @param recipe the recipe to add to the users list.
	 * @return true if the item was added
	 */
	public boolean addRecipe(Recipe recipe) {
		if (recipe == null) {
			throw new IllegalArgumentException("Recipe cannot be null");
		}
		
		String query = Utilities.SQLConstants.INSERT_RECIPE_FOR_USER;
		query = String.format(query, recipe.getRecipeName(), LoginManager.getUsername(),
				recipe.getRecipeDescription(), recipe.getRecipeTotalTime(),
				recipe.getRecipeSteps());
		
		try {
			this.recipes.add(recipe);
			return ConnectionManager.alterDataSQL(query);
		} catch (SQLException e) {
			return false;
		}		
	}
	
	/*
	 * Remove a recipe to the users list.
	 * 
	 * @precondition recipe != null
	 * @postcondition !this.recipes.contains(recipe)
	 * 
	 * @param recipe the recipe to remove from the users list.
	 * @return true if the item was remove
	 */
	public boolean removeRecipe(Recipe recipe) {
		if (recipe == null) {
			throw new IllegalArgumentException("Recipe cannot be null");
		}
		
		for (Recipe current : this.recipes) {
			if (current.getRecipeName().equals(recipe.getRecipeName())) {
				this.recipes.remove(current);
				break;
			}
		}
		
		return ConnectionManager.addRecipeForUser(recipe);	
	}
}
