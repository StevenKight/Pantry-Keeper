package edu.westga.cs3212.pantrykeeper.server;

import java.util.List;

import com.google.gson.annotations.SerializedName;

import edu.westga.cs3212.pantrykeeper.model.Ingredient;

/**
 * Response class
 * 
 * @author Gavin Coppola
 * @version Spring 2023
 *
 */
public class IngredientResponse {
	@SerializedName("code")
	private String code;

	@SerializedName("content")
	private List<Ingredient> ingredients;

	/**
	 * Gets the response code
	 * 
	 * @return String code
	 */
	public String getCode() {
		return this.code;
	}

	/**
	 * Sets the code
	 * 
	 * @param code code to set
	 */
	public void setCode(String code) {
		this.code = code;
	}

	/**
	 * Getter for ingredients
	 * 
	 * @return ingredient the ingredients
	 */
	public List<Ingredient> getIngredients() {
		return this.ingredients;
	}

	/**
	 * Setter for ingredients
	 * 
	 * @param ingredients the ingredients to set
	 */
	public void setIngredients(List<Ingredient> ingredients) {
		this.ingredients = ingredients;
	}
}
