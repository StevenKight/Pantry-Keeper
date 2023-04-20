package edu.westga.cs3212.pantrykeeper.server;

import java.util.List;

import com.google.gson.annotations.SerializedName;

import edu.westga.cs3212.pantrykeeper.model.Recipe;
import edu.westga.cs3212.pantrykeeper.model.RecipeJson;

/**
 * Response class
 * 
 * @author Gavin Coppola
 * @version Spring 2023
 *
 */
public class RecipeResponse {
	@SerializedName("code")
	private String code;

	@SerializedName("content")
	private List<RecipeJson> recipes;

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
	public List<RecipeJson> getRecipes() {
		return this.recipes;
	}

	/**
	 * Setter for ingredients
	 * 
	 * @param recipes the recipes to set
	 */
	public void setRecipes(List<RecipeJson> recipes){
		this.recipes = recipes;
	}

//	public void setIngredients(List<Recipe> recipes) {
//		this.recipes = recipes;
//	}
}
