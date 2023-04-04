package edu.westga.cs3212.pantrykeeper.server;

/**
 * Request for ingredients
 * 
 * @author Gavin Coppola
 * @version Spring 2023
 *
 */

public class RecipeRequest extends Request {
	private String username;
	private String recipe;
	private String description;
	private String time;
	private String steps;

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

	/**
	 * Getter for description
	 * 
	 * @return the description
	 */
	public String getDescription() {
		return this.description;
	}

	/**
	 * Setter for description
	 * 
	 * @param description the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * Getter for time
	 * 
	 * @return the time
	 */
	public String getTime() {
		return this.time;
	}

	/**
	 * Setter for time
	 * 
	 * @param time the time to set
	 */
	public void setTime(String time) {
		this.time = time;
	}

	/**
	 * Getter for steps
	 * 
	 * @return the steps
	 */
	public String getSteps() {
		return this.steps;
	}

	/**
	 * Setter for steps
	 * 
	 * @param steps the steps to set
	 */
	public void setSteps(String steps) {
		this.steps = steps;
	}
}
