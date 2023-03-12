package edu.westga.cs3212.pantrykeeper.server;

import java.util.List;
import java.util.Map;

import com.google.gson.annotations.SerializedName;

import edu.westga.cs3212.pantrykeeper.model.Ingredient;

/**
 * Response class
 * 
 * @author Gavin Coppola
 * @version Spring 2023
 *
 */
public class IngredientResponse{
	@SerializedName("code")
	private String code;

	@SerializedName("content")
	private List<Ingredient> ingredients;

//	private Map<String, String> content;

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
//
//	/**
//	 * Gets content of response
//	 * 
//	 * @return Map content
//	 */
//	public Map<String, String> getContent() {
//		return this.content;
//	}
//
//	/**
//	 * Sets the content of the response
//	 * 
//	 * @param content content to set
//	 */
//	public void setContent(Map<String, String> content) {
//		this.content = content;
//	}

	public List<Ingredient> getIngredients() {
		return this.ingredients;
	}

	public void setIngredients(List<Ingredient> ingredients) {
		this.ingredients = ingredients;
	}
}
