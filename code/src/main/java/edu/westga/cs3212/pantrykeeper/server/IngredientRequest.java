package edu.westga.cs3212.pantrykeeper.server;

import edu.westga.cs3212.pantrykeeper.model.Ingredient;

/**
 * Request for ingredients
 * 
 * @author Gavin Coppola
 * @version Spring 2023
 *
 */

public class IngredientRequest extends Request {
	private String username;
	private String recipe;
	private Ingredient ingredient;

	/**
	 * Getter for content
	 * 
	 * @return String user of creds
	 */
	public String getUser() {
		return this.username;
	}

	/**
	 * Setter for content
	 * 
	 * @param user user to set
	 */
	public void setUser(String user) {
		this.username = user;
	}

	/**
	 * Getter for ingredient
	 * 
	 * @return the ingredient
	 */
	public Ingredient getIngredient() {
		return this.ingredient;
	}

	/**
	 * Setter for ingredient
	 * 
	 * @param ingredient the ingredient to set
	 */
	public void setIngredient(Ingredient ingredient) {
		this.ingredient = ingredient;
	}

	/**
	 * Getter for recipe
	 * 
	 * @return the recipe
	 */
	public String getRecipe() {
		return this.recipe;
	}

	/**
	 * Setter for recipe
	 * 
	 * @param recipe the recipe to set
	 */
	public void setRecipe(String recipe) {
		this.recipe = recipe;
	}
}
