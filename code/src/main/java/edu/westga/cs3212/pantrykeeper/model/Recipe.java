package edu.westga.cs3212.pantrykeeper.model;

import java.util.ArrayList;

/**
 * The Recipe class
 * 
 * @author Garrett Brenner
 */
public class Recipe {

	private String recipeName;
	private String recipeDescription;
	private String recipeTotalTime;
	private ArrayList<String> recipeSteps;
	private IngredientManager ingredients;

	/**
	 * Creates a new recipe object
	 * 
	 * @preconditions recipename != null && !recipeName.isBlank() &&
	 *                !recipeName.isEmpty() && recipeDesc != null
	 * @postconditions none
	 * 
	 * @param recipeName  the name of the recipe
	 * @param recipeDesc  the description of the recipe
	 * @param recipeHours the hours it takes to make the recipe
	 * @param recipeMins  the minutes it takes to make the recipe
	 */
	public Recipe(String recipeName, String recipeDesc, String recipeHours, String recipeMins) {
		this(recipeName, recipeDesc, recipeHours, recipeMins, false);
		this.ingredients = new IngredientManager(recipeName);
	}

	/**
	 * Creates a new recipe object
	 * 
	 * @preconditions recipename != null && !recipeName.isBlank() &&
	 *                !recipeName.isEmpty() && recipeDesc != null
	 * @postconditions none
	 * 
	 * @param recipeName  the name of the recipe
	 * @param recipeDesc  the description of the recipe
	 * @param recipeHours the hours it takes to make the recipe
	 * @param recipeMins  the minutes it takes to make the recipe
	 * @param test
	 */
	public Recipe(String recipeName, String recipeDesc, String recipeHours, String recipeMins, boolean test) {
		if (recipeName == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_RECIPE_NAME);
		}
		if (recipeName.isBlank() | recipeName.isEmpty()) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.BLANK_OR_EMPTY_RECIPE_NAME);
		}
		if (recipeDesc == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_RECIPE_DESCRIPTION);
		}

		this.recipeName = recipeName;
		this.recipeDescription = recipeDesc;
		this.recipeSteps = new ArrayList<String>();

		this.setRecipeTotalTime(recipeHours, recipeMins);
	}

	/**
	 * Gets the recipe name.
	 * 
	 * @return the recipeName
	 */
	public String getRecipeName() {
		return this.recipeName;
	}

	/**
	 * Sets the recipe name.
	 * 
	 * @preconditions recipename != null && !recipeName.isBlank() &&
	 *                !recipeName.isEmpty()
	 * @postconditions none
	 * 
	 * @param recipeName the recipeName to set
	 */
	public void setRecipeName(String recipeName) {
		if (recipeName == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_RECIPE_NAME);
		}
		if (recipeName.isBlank() | recipeName.isEmpty()) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.BLANK_OR_EMPTY_RECIPE_NAME);
		}
		this.recipeName = recipeName;
	}

	/**
	 * Gets the recipe description.
	 * 
	 * @return the recipeDescription
	 */
	public String getRecipeDescription() {
		return this.recipeDescription;
	}

	/**
	 * Sets the recipeDescription.
	 * 
	 * @preconditions recipeDescription !- null
	 * @postconditions none
	 * 
	 * @param recipeDescription the recipeDescription to set
	 */
	public void setRecipeDescription(String recipeDescription) {
		if (recipeDescription == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_RECIPE_DESCRIPTION);
		}
		this.recipeDescription = recipeDescription;
	}

	/**
	 * Gets the recipes total time to make.
	 * 
	 * @return the recipeTotalTime
	 */
	public String getRecipeTotalTime() {
		return this.recipeTotalTime;
	}

	/**
	 * Sets the total time of a recipe.
	 * 
	 * @param recipeHours the hours it takes to make this recipe.
	 * @param recipeMins  the minutes it takes to make this recipe.
	 */
	public void setRecipeTotalTime(String recipeHours, String recipeMins) {
		if (recipeHours != null && recipeMins != null) {
			this.recipeTotalTime = recipeHours + ":" + recipeMins;
		} else if (recipeHours == null && recipeMins != null) {
			this.recipeTotalTime = "00:" + recipeMins;
		} else if (recipeMins == null && recipeHours != null) {
			this.recipeTotalTime = recipeHours + ":00";
		} else {
			this.recipeTotalTime = "00:00";
		}
	}

	/**
	 * Gets the steps fro the recipe.
	 * 
	 * @return the recipeSteps
	 */
	public ArrayList<String> getRecipeSteps() {
		return this.recipeSteps;
	}

	/**
	 * Sets the steps for the recipe.
	 * 
	 * @param recipeSteps the recipeSteps to set
	 */
	public void setRecipeSteps(ArrayList<String> recipeSteps) {
		if (recipeSteps == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_RECIPE_STEPS);
		}
		this.recipeSteps = recipeSteps;
	}

	/**
	 * gets the ingredients
	 * 
	 * @return the ingredients
	 */
	public IngredientManager getIngredients() {
		return this.ingredients;
	}
}
