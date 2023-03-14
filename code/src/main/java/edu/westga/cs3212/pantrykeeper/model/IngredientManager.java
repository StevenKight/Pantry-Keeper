package edu.westga.cs3212.pantrykeeper.model;

import java.sql.SQLException;
import java.util.ArrayList;

import org.zeromq.ZMQ.Socket;

import com.google.gson.Gson;

import edu.westga.cs3212.pantrykeeper.server.IngredientRequest;
import edu.westga.cs3212.pantrykeeper.server.IngredientResponse;
import edu.westga.cs3212.pantrykeeper.server.Request;
import edu.westga.cs3212.pantrykeeper.server.Response;
import edu.westga.cs3212.pantrykeeper.server.Server;

/**
 * Class to define storage of ingredients for a logged in user.
 * 
 * @author Steven Kight
 * @version Spring 2023
 *
 */
public class IngredientManager {

	private static ArrayList<Ingredient> ingredients;

	private static String username;

	/**
	 * returns the list of ingredients for the current user.
	 * 
	 * @return the list of ingredients.
	 */
	public static ArrayList<Ingredient> getIngredients() {
		return ingredients;
	}

	/**
	 * Clears user data for logout.
	 */
	public static void clear() {
		username = "";
		ingredients = new ArrayList<Ingredient>();
	}

	/**
	 * Loads ingredients for a given user.
	 * 
	 * @param loadUser The username of the user to load.
	 * @return The list of ingredients for the user.
	 * @throws SQLException
	 */
	public static ArrayList<Ingredient> loadUser(String loadUser) throws SQLException {
		username = loadUser;
		ingredients = new ArrayList<Ingredient>();
		loadAllIngredients();

		return ingredients;
	}

	private static void loadAllIngredients() throws SQLException {
		IngredientRequest content = new IngredientRequest();
		content.setType(Utilities.RequestTypes.GET_INGREDIENTS);
		content.setUser(username);

		Gson gson = new Gson();

		IngredientResponse response = gson.fromJson(sendAndRecieve(createJson(content, gson)),
				IngredientResponse.class);

		formatIngredients(response);
	}

	private static String createJson(Request request, Gson gson) {
		String json = gson.toJson(request);

		return json;

	}

	private static void formatIngredients(IngredientResponse ingredientResponse) {
		ingredients.addAll(ingredientResponse.getIngredients());
	}

	private static String sendAndRecieve(String json) {
		System.out.println("Sending");
		Socket socket = Server.sendRequest(json);
		System.out.println("Receiving");
		String returnMessage = Server.receiveRequest(socket);

		System.out.println(returnMessage);
		return returnMessage;
	}

	/**
	 * Adds a new ingredient to the user.
	 * 
	 * @pre none
	 * @post ingredients.size() = @pre ingredients.size() + 1
	 * 
	 * @param newIngredient The ingredient to add for the user.
	 * @return true (as specified by {@link java.util.Collection#add()
	 *         Collection.add})
	 * @throws SQLException
	 */
	public static boolean addIngredient(Ingredient newIngredient) throws SQLException {

		if (newIngredient == null) {
			throw new NullPointerException("New ingredient cannot be null.");
		}

		if (doesIngredientExist(newIngredient)) {
			return false;
		}

		IngredientRequest content = new IngredientRequest();
		content.setType(Utilities.RequestTypes.ADD_INGREDIENT);
		content.setUser(username);
		content.setIngredient(newIngredient);

		Gson gson = new Gson();

		Response response = gson.fromJson(sendAndRecieve(createJson(content, gson)), Response.class);

		if (Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.SUCCESS) {
			loadAllIngredients();
			return true;
		}
		return false;
	}

	/**
	 * Checks if an item exists in the database
	 * 
	 * @param ingredient the ingredient to check
	 * @return boolean true if it exists false if not
	 */
	public static boolean doesIngredientExist(Ingredient ingredient) {
		IngredientRequest content = new IngredientRequest();
		content.setType(Utilities.RequestTypes.CHECK_INGREDIENT);
		content.setUser(username);
		content.setIngredient(ingredient);

		Gson gson = new Gson();

		Response response = gson.fromJson(sendAndRecieve(createJson(content, gson)), Response.class);

		if (Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.EXISTS) {
			return true;
		}
		return false;
	}

	/**
	 * Removes an ingredient to the user.
	 * 
	 * @pre none
	 * @post ingredients.size() = @pre ingredients.size() - 1
	 * 
	 * @param removeIngredient The ingredient to remove for the user.
	 * @return true if this list contained the specified element
	 * @throws SQLException
	 */
	public static boolean removeIngredient(Ingredient removeIngredient) throws SQLException {

		if (removeIngredient == null) {
			return false;
		}

		String query = Utilities.SQLConstants.REMOVE_INGREDIENTS_FOR_USER;
		query = String.format(query, removeIngredient.getName(), removeIngredient.getQuantity(),
				removeIngredient.getIngredientMeasurementType().getAbbrev(), username);

		ConnectionManager.alterDataSQL(query);
		resetSequencing();
		return ingredients.remove(removeIngredient);
	}

	private static void resetSequencing() throws SQLException {
		String query = Utilities.SQLConstants.RESET_INGREDIENTS_SEQUENCE;

		ConnectionManager.alterDataSQL(query);
	}

}
