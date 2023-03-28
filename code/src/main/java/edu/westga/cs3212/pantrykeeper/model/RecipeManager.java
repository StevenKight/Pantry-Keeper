package edu.westga.cs3212.pantrykeeper.model;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Class to define a RecipeManager object.
 * This is a wrapper for a list of recipes.
 * 
 * @author Steven Kight
 * @version Spring 2023
 *
 */
public class RecipeManager {
	
	private ArrayList<Recipe> recipes;

	private String username;

	/**
	 * Getter for the list of recipes.
	 * 
	 * @return The list of all a user's recipes.
	 */
	public ArrayList<Recipe> getRecipes() {
		return recipes;
	}
	
	/**
	 * Initializes a new Recipe Manager.
	 * 
	 * @precondition none
	 * @postcondition this.username == LoginManager.getUsername() &
	 * 					this.recipes.contains(all user's recipes)
	 */
	public RecipeManager() {
		this.username = LoginManager.getUsername();
		this.recipes = new ArrayList<Recipe>();
		
		this.loadAllRecipes();
	}

	private void loadAllRecipes() {
		this.recipes.clear();
		
		String query = "Select * from Recipes where username=\"%s\""; // TODO: Move to server
		ArrayList<Object[]> response = null;
		try {
			response = ConnectionManager.retreiveDataSQL(String.format(query, this.username));
		} catch (SQLException e) {
			e.printStackTrace();
		}

		this.formatRecipes(response);
	}
	
	private void formatRecipes(ArrayList<Object[]> recipesResponse) {
		
		if (recipesResponse == null) {
			throw new IllegalArgumentException("Unknown recipes");
		}
		
		List<Recipe> recipes = new ArrayList<Recipe>();
		for (Object[] curr : recipesResponse) {
			String recipeName = (String) curr[0];
			String recipeDescription = (String) curr[2];
			String recipeTotalTime = (String) curr[3];
			String recipeSteps = (String) curr[4];
			String hours = recipeTotalTime.split(":")[0];
			String minutes = recipeTotalTime.split(":")[1];
			
			Recipe newRecipe = new Recipe(recipeName, recipeDescription, hours, minutes);
			
			ArrayList<String> steps = new ArrayList<String>();
			String[] split = recipeSteps.split("::`::");
			for(String step : split) {
				steps.add(step);
			}
			
			newRecipe.setRecipeSteps(steps);
			recipes.add(newRecipe);
		}
		
		this.recipes.addAll(recipes);
	}
}
