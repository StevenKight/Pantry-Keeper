package edu.westga.cs3212.pantrykeeper.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.google.gson.annotations.SerializedName;

/**
 * The Recipe class
 * 
 * @author Garrett Brenner
 * 
 * @version Spring 2023
 */
public class Recipe {

	private static final String DELIMETER = "::`::";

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
	private IngredientManager ingredients;
	private int isMakable;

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
		if (recipeName == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_RECIPE_NAME);
		}
		if (recipeName.isBlank() | recipeName.isEmpty()) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.BLANK_OR_EMPTY_RECIPE_NAME);
		}
		if (recipeDesc == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_RECIPE_DESCRIPTION);
		}

		this.isMakable = 0;
		this.recipeName = recipeName;
		this.recipeDescription = recipeDesc;
		this.recipeSteps = "";

		this.setRecipeTotalTime(recipeHours, recipeMins);

		this.loadIngredients();
	}

	/**
	 * Loads the ingredients for a recipe.
	 */
	public void loadIngredients() {
		this.ingredients = new IngredientManager(LoginManager.getUsername(), this.recipeName);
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
	 * Gets the steps for the recipe as a list.
	 * 
	 * @return the recipeSteps as a list
	 */
	public List<String> getRecipeStepsList() {
		return Arrays.asList(this.recipeSteps.split(DELIMETER));
	}

	/**
	 * Gets the steps for the recipe as a list.
	 * 
	 * @return the recipeSteps as a list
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
		if (recipeSteps == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_RECIPE_STEPS);
		}
		this.recipeSteps = recipeSteps;
	}

	/**
	 * Gets the ingredient manager for the recipe which holds the ingredients.
	 * 
	 * @return the ingredients
	 */
	public IngredientManager getIngredients() {
		return this.ingredients;
	}

	/**
	 * Adds a step to the recipe
	 * 
	 * @param step the step to add
	 * @return true if step is added
	 */
	public boolean addStep(String step) {
		if (step == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_STEP_ERROR);
		}
		if (step.isBlank()) {
			return true;
		}
		if (this.recipeSteps.isBlank()) {
			this.recipeSteps += step;
		} else {
			this.recipeSteps += DELIMETER + step;
		}

		return this.updateSteps();
	}

	/**
	 * Removes the step from the recipe
	 * 
	 * @param step the step to remove
	 * @return true if the step is removed
	 */
	public boolean removeStep(String step) {
		if (step == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_STEP_ERROR);
		}
		if (step.isBlank() | step.isEmpty()) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.BLANK_OR_EMPTY_STEP_ERROR);
		}

		ArrayList<String> steps = new ArrayList<String>(this.getRecipeStepsList());
		steps.remove(step);

		this.recipeSteps = String.join(DELIMETER, steps);

		return this.updateSteps();
	}

	private boolean updateSteps() {
		return ConnectionManager.updateRecipeStep(this.recipeSteps, this.recipeName);
	}

	/**
	 * Check makable.
	 *
	 * @param ingredients the ingredients
	 */
	public void checkMakable(IngredientManager ingredients) {
		if (ingredients == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_INGREDIENT_MANAGER);
		}

		int count = 0;
		for (Ingredient current : this.ingredients.getIngredients()) {
			if (ingredients.contains(current)) {
				count++;
			}
		}

		if (count == 0) {
			this.isMakable = -1;
		} else if (count == this.ingredients.getIngredients().size()) {
			this.isMakable = 1;
		} else {
			this.isMakable = 0;
		}
	}

	/**
	 * Gets the isMakable property.
	 * 
	 * @return the isMakable
	 */
	public int getIsMakable() {
		return this.isMakable;
	}
}
