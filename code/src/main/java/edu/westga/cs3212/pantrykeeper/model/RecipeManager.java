package edu.westga.cs3212.pantrykeeper.model;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.zeromq.ZMQ.Socket;

import com.google.gson.Gson;

import edu.westga.cs3212.pantrykeeper.server.Request;
import edu.westga.cs3212.pantrykeeper.server.Server;

public class RecipeManager {
	
	private ArrayList<Recipe> recipes;
	
	public ArrayList<Recipe> getRecipes() {
		return recipes;
	}

	private String username;
	
	public RecipeManager() {
		this.username = LoginManager.getUsername();
		this.recipes = new ArrayList<Recipe>();
		
		this.loadAllRecipes();
	}

	private void loadAllRecipes() {
		this.recipes.clear();
		
		String query = "Select * from Recipes where username=\"%s\"";
		ArrayList<Object[]> response = null;
		try {
			response = ConnectionManager.retreiveDataSQL(String.format(query, this.username));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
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
			
			Recipe newRecipe = new Recipe(recipeName, recipeDescription, recipeTotalTime.split(":")[0], recipeTotalTime.split(":")[1]);
			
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
	
	private String createJson(Request request, Gson gson) { // TODO: Refractor out
		String json = gson.toJson(request);
		return json;
	}
	
	private String sendAndRecieve(String json) { // TODO: Refractor out
		Socket socket = Server.sendRequest(json);
		String returnMessage = Server.receiveRequest(socket);
		return returnMessage;
	}
}
