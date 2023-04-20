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
		
		if (this.findRecipe(recipe) != null) {
			return false;
		}
		
		this.recipes.add(recipe);
		return ConnectionManager.addRecipeForUser(recipe);	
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
		
		Recipe foundRecipe = this.findRecipe(recipe);
		if (foundRecipe != null) {
			this.recipes.remove(foundRecipe);
			return ConnectionManager.removeRecipeForUser(foundRecipe);
		}
		for (Recipe current : this.recipes) {
			if (current.getRecipeName().equalsIgnoreCase(recipe.getRecipeName())) {
				
			}
		}
		
		return false;	
	}
	
	private Recipe findRecipe(Recipe recipe) {
		for (Recipe current : this.recipes) {
			if (current.getRecipeName().equalsIgnoreCase(recipe.getRecipeName())) {
				return current;
			}
		}
		
		return null;
	}
}
