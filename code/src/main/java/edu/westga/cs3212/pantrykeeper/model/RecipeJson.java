package edu.westga.cs3212.pantrykeeper.model;

import com.google.gson.annotations.SerializedName;

/**
 * The Recipe class
 * 
 * @author Garrett Brenner
 * 
 * @version Spring 2023
 */
public class RecipeJson {
	@SerializedName("username")
	private String username;
	@SerializedName("recipename")
	private String recipeName;
	@SerializedName("recipeDescription")
	private String recipeDescription;
	@SerializedName("recipeTotalTime")
	private String recipeTotalTime;
	@SerializedName("recipeSteps")
	private String recipeSteps;

	/**
	 * Creates a new recipe object
	 * 
	 * @preconditions recipename != null && !recipeName.isBlank() &&
	 *                !recipeName.isEmpty() && recipeDesc != null
	 * @postconditions none
	 * 
	 * @param recipeName      the name of the recipe
	 * @param recipeDesc      the description of the recipe
	 * @param recipeTotalTime the hours it takes to make the recipe
	 * @param recipeSteps     the recipe steps
	 * @param username        the username
	 */
	public RecipeJson(String recipeName, String username, String recipeDesc, String recipeTotalTime,
			String recipeSteps) {
		if (recipeName == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_RECIPE_NAME);
		}
		if (recipeName.isBlank() | recipeName.isEmpty()) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.BLANK_OR_EMPTY_RECIPE_NAME);
		}
		if (recipeDesc == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_RECIPE_DESCRIPTION);
		}
		this.username = username;
		this.recipeName = recipeName;
		this.recipeDescription = recipeDesc;
		this.recipeTotalTime = recipeTotalTime;
		this.recipeSteps = recipeSteps;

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
	 * @param recipeTotalTime the hours it takes to make this recipe.
	 * 
	 */
	public void setRecipeTotalTime(String recipeTotalTime) {
		this.recipeTotalTime = recipeTotalTime;
	}

	/**
	 * Gets the steps fro the recipe.
	 * 
	 * @return the recipeSteps
	 */
	public String getRecipeSteps() {
		return this.recipeSteps;
	}

	/**
	 * Sets the steps for the recipe.
	 * 
	 * @param recipeSteps the recipeSteps to set
	 */
	public void setRecipeSteps(String recipeSteps) {
		this.recipeSteps = recipeSteps;
	}

}
