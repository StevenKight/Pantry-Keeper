package edu.westga.cs3212.pantrykeeper.model;

import java.sql.SQLException;
import java.util.ArrayList;

import org.zeromq.ZMQ.Socket;

import com.google.gson.Gson;

import edu.westga.cs3212.pantrykeeper.server.IngredientRequest;
import edu.westga.cs3212.pantrykeeper.server.Request;
import edu.westga.cs3212.pantrykeeper.server.Response;
import edu.westga.cs3212.pantrykeeper.server.Server;
import edu.westga.cs3212.pantrykeeper.server.UserRequest;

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

	private static boolean loadAllIngredients() throws SQLException {
		IngredientRequest content = new IngredientRequest();
		content.setType(Utilities.RequestTypes.GET_INGREDIENTS);
		content.setUser(username);
		
		Gson gson = new Gson();

		Response response = gson.fromJson(sendAndRecieve(createJson(content, gson)), Response.class);

		if (Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.SUCCESS) {
			formatIngredients(response);
			return true;
		}
		return false;

//		ingredients = new ArrayList<Ingredient>();
//
//		ArrayList<Object[]> rows = ConnectionManager.retreiveDataSQL(String.format(query, username));
//		formatIngredients(rows);
	}

	private static String createJson(Request request, Gson gson) {
		String json = gson.toJson(request);

		return json;

	}

	private static void formatIngredients(ArrayList<Object[]> rows) {

		
		
		for (Object[] row : rows) {
			String name = (String) row[0];
			int quantity = (int) row[1];
			String abbrev = (String) row[2];

			Measurement measure = Measurement.of(abbrev);

			ingredients.add(new Ingredient(name, quantity, measure));
		}

	}

	private static String sendAndRecieve(String json) {
		Socket socket = Server.sendRequest(json);
		String returnMessage = Server.receiveRequest(socket);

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

		String query = Utilities.SQLConstants.INSERT_INGREDIENTS_FOR_USER;
		query = String.format(query, newIngredient.getName(), newIngredient.getQuantity(),
				newIngredient.getIngredientMeasurementType().getAbbrev(), username);

		ConnectionManager.alterDataSQL(query);
		return ingredients.add(newIngredient);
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
