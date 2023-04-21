package edu.westga.cs3212.pantrykeeper.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;

import edu.westga.cs3212.pantrykeeper.model.Utilities.SQLConstants;
import edu.westga.cs3212.pantrykeeper.server.Communication;
import edu.westga.cs3212.pantrykeeper.server.IngredientRequest;
import edu.westga.cs3212.pantrykeeper.server.IngredientResponse;
import edu.westga.cs3212.pantrykeeper.server.RecipeRequest;
import edu.westga.cs3212.pantrykeeper.server.RecipeResponse;
import edu.westga.cs3212.pantrykeeper.server.Request;
import edu.westga.cs3212.pantrykeeper.server.Response;
import edu.westga.cs3212.pantrykeeper.server.Server;
import edu.westga.cs3212.pantrykeeper.server.UserRequest;

/**
 * Class for managing the connection to the server.
 * 
 * @author Steven Kight
 * @version Spring 2023
 */
public class ConnectionManager {

	private static boolean isTest;
	private static Communication serverCommunication;

	/**
	 * Sets the communication server.
	 */
	public static void setCommunicationServer() {
		serverCommunication = new Server();
	}

	/**
	 * Sets the communication mock.
	 *
	 * @param communicationMethod The new communication mock
	 */
	public static void setCommunicationMock(Communication communicationMethod) {
		serverCommunication = communicationMethod;
	}

	/**
	 * enables the connection manager to avoid server connection.
	 */
	public static void enableTesting() {
		isTest = true;
	}

	// True server for running >>

	/**
	 * Checks if user is authorized.
	 *
	 * @param user     username of user
	 * @param password password of user
	 * @return boolean true if authorized false if not
	 */
	public static boolean authorize(String user, String password) {

		UserRequest content = new UserRequest();
		content.setType(Utilities.RequestTypes.AUTHORIZE);
		content.setUser(user);
		content.setPassword(password);

		Gson gson = new Gson();
		String json = createJson(content, gson);

		Response response = null;
		if (isTest) {
			response = mockAuthorize(user, password);
		} else {
			response = gson.fromJson(sendAndRecieve(json), Response.class);
		}

		if (Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.AUTHORIZED) {
			return true;
		}
		return false;
	}

	/**
	 * Checks if user exists.
	 *
	 * @param username username of user
	 * @return boolean true if exists false if not
	 */
	public static boolean checkIfUserExists(String username) {

		UserRequest content = new UserRequest();
		content.setType(Utilities.RequestTypes.CHECK_USER);
		content.setUser(username);
		content.setPassword("");

		Gson gson = new Gson();
		String json = createJson(content, gson);

		Response response = null;
		if (isTest) {
			response = mockCheckIfUserExists(username);
		} else {
			response = gson.fromJson(sendAndRecieve(json), Response.class);
		}

		if (Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.SUCCESS) {
			return true;
		}
		return false;

	}

	/**
	 * Creates a user.
	 *
	 * @param username username of user
	 * @param password password of user
	 * @return boolean true if added false if not
	 */
	public static boolean insertUser(String username, String password) {

		UserRequest content = new UserRequest();
		content.setType(Utilities.RequestTypes.CREATE_USER);
		content.setUser(username);
		content.setPassword(password);

		Gson gson = new Gson();
		String json = createJson(content, gson);

		Response response = null;
		if (isTest) {
			response = mockInsertUser(username, password);
		} else {
			response = gson.fromJson(sendAndRecieve(json), Response.class);
		}

		return Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.SUCCESS;

	}

	/**
	 * Adds the user ingredient.
	 *
	 * @param username      the username to add to
	 * @param newIngredient the new ingredient
	 * @return true, if successful
	 */
	public static boolean addUserIngredient(String username, Ingredient newIngredient) {

		IngredientRequest content = new IngredientRequest();
		content.setType(Utilities.RequestTypes.ADD_INGREDIENT);
		content.setUser(username);
		content.setIngredient(newIngredient);

		Gson gson = new Gson();
		String json = createJson(content, gson);

		Response response = null;
		if (isTest) {
			response = mockAddUserIngredient(username, newIngredient);
		} else {
			response = gson.fromJson(sendAndRecieve(json), Response.class);
		}

		return Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.SUCCESS;
	}

	/**
	 * Adds the recipe ingredient.
	 *
	 * @param username      the user to add to
	 * @param newIngredient the new ingredient
	 * @param recipeName    the recipe name
	 * @return true, if successful
	 */
	public static boolean addRecipeIngredient(String username, Ingredient newIngredient, String recipeName) {
		IngredientRequest content = new IngredientRequest();
		content.setType(Utilities.RequestTypes.ADD_RECIPE_INGREDIENT);
		content.setUser(username);
		content.setIngredient(newIngredient);
		content.setRecipe(recipeName);

		Gson gson = new Gson();

		Response response = null;
		if (isTest) {
			response = mockAddRecipeIngredient(newIngredient, recipeName);
		} else {
			response = gson.fromJson(sendAndRecieve(createJson(content, gson)), Response.class);
		}

		return Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.SUCCESS;
	}

	/**
	 * Adds the recipe step
	 * 
	 * @param step       the new step
	 * @param recipeName the recipe ame
	 * @return true, if successful
	 */
	public static boolean updateRecipeStep(String step, String recipeName) {
		RecipeRequest content = new RecipeRequest();
		content.setType(Utilities.RequestTypes.ALTER_RECIPE_STEP);
		content.setUser(LoginManager.getUsername());
		content.setRecipe(recipeName);
		content.setSteps(step);

		Gson gson = new Gson();

		Response response = null;
		if (isTest) {
			response = mockUpdateRecipeStep(step, recipeName);
		} else {
			response = gson.fromJson(sendAndRecieve(createJson(content, gson)), Response.class);
		}

		return Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.SUCCESS;
	}

	/**
	 * Removes the user ingredient.
	 *
	 * @param username         the username to remove from
	 * @param removeIngredient the remove ingredient
	 * @return true, if successful
	 */
	public static boolean removeUserIngredient(String username, Ingredient removeIngredient) {
		IngredientRequest content = new IngredientRequest();
		content.setType(Utilities.RequestTypes.REMOVE_USER_INGREDIENT);
		content.setUser(username);
		content.setIngredient(removeIngredient);

		Gson gson = new Gson();

		Response response = null;
		if (isTest) {
			response = mockRemoveUserIngredient(username, removeIngredient);
		} else {
			response = gson.fromJson(sendAndRecieve(createJson(content, gson)), Response.class);
		}

		return Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.SUCCESS;
	}

	/**
	 * Removes the recipe ingredient.
	 *
	 * @param username         the user to remove from
	 * @param removeIngredient the remove ingredient
	 * @param recipeName       the recipe name
	 * @return true, if successful
	 */
	public static boolean removeRecipeIngredient(String username, Ingredient removeIngredient, String recipeName) {
		IngredientRequest content = new IngredientRequest();
		content.setType(Utilities.RequestTypes.REMOVE_RECIPE_INGREDIENT);
		content.setUser(username);
		content.setIngredient(removeIngredient);
		content.setRecipe(recipeName);

		Gson gson = new Gson();

		Response response = null;
		if (isTest) {
			response = mockRemoveRecipeIngredient(removeIngredient, recipeName);
		} else {
			response = gson.fromJson(sendAndRecieve(createJson(content, gson)), Response.class);
		}

		return Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.SUCCESS;
	}

	/**
	 * Load all user ingredients.
	 *
	 * @param username the username to load
	 * @return the list
	 */
	public static List<Ingredient> loadAllUserIngredients(String username) {

		IngredientRequest content = new IngredientRequest();
		content.setType(Utilities.RequestTypes.GET_INGREDIENTS);
		content.setUser(username);

		Gson gson = new Gson();
		String json = createJson(content, gson);

		IngredientResponse response = null;
		if (isTest) {
			response = mockLoadAllUserIngredients(username);
		} else {
			response = gson.fromJson(sendAndRecieve(json), IngredientResponse.class);
		}

		List<Ingredient> ingredientsResponse = response.getIngredients();

		for (Ingredient curr : ingredientsResponse) {
			curr.updateIngredientMeasurementType();
		}

		return ingredientsResponse;
	}

	/**
	 * Load all recipe ingredients.
	 *
	 * @param username   the user to load
	 * @param recipeName the recipe name
	 * @return the list
	 */
	public static List<Ingredient> loadAllRecipeIngredients(String username, String recipeName) {
		IngredientRequest content = new IngredientRequest();
		content.setType(Utilities.RequestTypes.GET_RECIPE_INGREDIENTS);
		content.setUser(username);
		content.setRecipe(recipeName);

		Gson gson = new Gson();

		IngredientResponse response = new IngredientResponse();
		if (isTest) {
			response = mockLoadAllRecipeIngredients(recipeName);
		} else {
			response = gson.fromJson(sendAndRecieve(createJson(content, gson)), IngredientResponse.class);
		}

		List<Ingredient> ingredientsResponse = response.getIngredients();

		for (Ingredient curr : ingredientsResponse) {
			curr.updateIngredientMeasurementType();
		}

		return ingredientsResponse;
	}

	/**
	 * Does ingredient exist.
	 *
	 * @param username   the username to check
	 * @param ingredient the ingredient
	 * @return true, if successful
	 */
	public static boolean doesIngredientExist(String username, Ingredient ingredient) {

		IngredientRequest content = new IngredientRequest();
		content.setType(Utilities.RequestTypes.CHECK_INGREDIENT);
		content.setUser(username);
		content.setIngredient(ingredient);

		Gson gson = new Gson();
		String json = createJson(content, gson);

		Response response = null;
		if (isTest) {
			response = mockDoesIngredientExist(username, ingredient);
		} else {
			response = gson.fromJson(sendAndRecieve(json), Response.class);
		}

		return Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.EXISTS;
	}

	/**
	 * Does ingredient exist.
	 *
	 * @param ingredient the ingredient
	 * @param recipename the name of the recipe
	 * @return true, if successful
	 */
	public static boolean doesRecipeIngredientExist(Ingredient ingredient, String recipename) {
		IngredientRequest content = new IngredientRequest();
		content.setType(Utilities.RequestTypes.CHECK_RECIPE_INGREDIENT);
		content.setUser(LoginManager.getUsername());
		content.setIngredient(ingredient);
		content.setRecipe(recipename);
		Gson gson = new Gson();
		String json = createJson(content, gson);

		Response response = null;
		if (isTest) {
			response = mockDoesRecipeIngredientExist(ingredient, recipename);
		} else {
			response = gson.fromJson(sendAndRecieve(json), Response.class);
		}

		return Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.EXISTS;
	}

	/**
	 * Load all user recipes.
	 *
	 * @return the list
	 */
	public static List<Recipe> loadAllUserRecipes() {
		RecipeRequest content = new RecipeRequest();
		content.setType(Utilities.RequestTypes.GET_RECIPES);
		content.setUser(LoginManager.getUsername());

		Gson gson = new Gson();

		RecipeResponse response;
		if (isTest) {
			response = mockLoadAllUserRecipes();
		} else {
			response = gson.fromJson(sendAndRecieve(createJson(content, gson)), RecipeResponse.class);
		}

		for (Recipe currentRecipe : response.getRecipes()) {
			currentRecipe.loadIngredients();
		}

		return response.getRecipes();
	}

	/**
	 * Add a recipe for a user
	 * 
	 * @param username  the user to add to
	 * @param newRecipe the recipe to add
	 * @return true, if successful
	 */
	public static boolean addRecipeForUser(String username, Recipe newRecipe) {
		RecipeRequest content = new RecipeRequest();
		content.setType(Utilities.RequestTypes.ADD_RECIPE);
		content.setUser(username);
		content.setRecipe(newRecipe.getRecipeName());
		content.setDescription(newRecipe.getRecipeDescription());
		content.setTime(newRecipe.getRecipeTotalTime());
		content.setSteps(newRecipe.getRecipeSteps());

		Gson gson = new Gson();
		String json = createJson(content, gson);

		Response response = null;
		if (isTest) {
			response = mockAddRecipeForUser(username, newRecipe);
		} else {
			response = gson.fromJson(sendAndRecieve(json), Response.class);
		}

		return Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.SUCCESS;
	}

	/**
	 * Add a recipe for a user
	 * 
	 * @param newRecipe the recipe to add
	 * @return true, if successful
	 */
	public static boolean removeRecipeForUser(Recipe newRecipe) {
		RecipeRequest content = new RecipeRequest();
		content.setType(Utilities.RequestTypes.REMOVE_RECIPE);
		content.setUser(LoginManager.getUsername());
		content.setRecipe(newRecipe.getRecipeName());

		Gson gson = new Gson();
		String json = createJson(content, gson);

		Response response = null;
		if (isTest) {
			response = mockRemoveRecipeForUser(newRecipe);
		} else {
			response = gson.fromJson(sendAndRecieve(json), Response.class);
		}

		return Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.SUCCESS;
	}

	/**
	 * Creates the json.
	 *
	 * @param request the request
	 * @param gson    the gson
	 * @return the string
	 */
	private static String createJson(Request request, Gson gson) {
		String json = gson.toJson(request);

		return json;

	}

	/**
	 * Send and recieve.
	 *
	 * @param json the json
	 * @return the string
	 */
	private static String sendAndRecieve(String json) {
		String returnMessage = serverCommunication.sendReceive(json);

		return returnMessage;
	}

	// Mock server for testing >>

	/**
	 * Mock authorize.
	 *
	 * @param user     the user
	 * @param password the password
	 * @return true, if successful
	 */
	private static Response mockAuthorize(String user, String password) {
		String query = Utilities.SQLConstants.SELECT_SPECIFIC_USER;

		boolean valid = false;
		ArrayList<Object[]> rows = retreiveDataSQL(String.format(query, user));
		for (Object[] row : rows) {
			String username = (String) row[0];

			if (username.equals(user)) {
				String actualPassword = (String) row[0];
				valid = actualPassword.equals(password);
				break;
			}
		}

		Response response = new Response();

		if (valid) {
			response.setCode(Integer.toString(Utilities.ResponseCodes.AUTHORIZED));
		} else {
			response.setCode(Integer.toString(Utilities.ResponseCodes.UNAUTHORIZED));
		}

		return response;
	}

	/**
	 * Mock check if user exists.
	 *
	 * @param username the username
	 * @return true, if successful
	 */
	private static Response mockCheckIfUserExists(String username) {
		String query = Utilities.SQLConstants.SELECT_SPECIFIC_USER;

		Response response = new Response();

		if (retreiveDataSQL(String.format(query, username)).size() == 1) {
			response.setCode(Integer.toString(Utilities.ResponseCodes.SUCCESS));
		} else {
			response.setCode(Integer.toString(Utilities.ResponseCodes.FAILURE));
		}

		return response;
	}

	/**
	 * Mock insert user.
	 *
	 * @param username the username
	 * @param password the password
	 * @return true, if successful
	 */
	private static Response mockInsertUser(String username, String password) {
		String query = Utilities.SQLConstants.INSERT_USER;
		query = String.format(query, username, password);

		return responseFromQuery(query, Utilities.ResponseCodes.SUCCESS, Utilities.ResponseCodes.FAILURE);
	}

	/**
	 * Mock add user ingredient.
	 *
	 * @param username      the username to add to
	 * @param newIngredient the new ingredient
	 * @return true, if successful
	 */
	private static Response mockAddUserIngredient(String username, Ingredient newIngredient) {
		String query = Utilities.SQLConstants.INSERT_INGREDIENTS_FOR_USER;
		query = String.format(query, newIngredient.getName(), newIngredient.getQuantity(),
				newIngredient.getIngredientMeasurementType().getAbbrev(), LoginManager.getUsername());

		return responseFromQuery(query, Utilities.ResponseCodes.SUCCESS, Utilities.ResponseCodes.FAILURE);
	}

	/**
	 * Mock add recipe ingredient.
	 *
	 * @param newIngredient the new ingredient
	 * @param recipeName    the recipe name
	 * @return true, if successful
	 */
	private static Response mockAddRecipeIngredient(Ingredient newIngredient, String recipeName) {
		String query = Utilities.SQLConstants.INSERT_INGREDIENTS_FOR_RECIPE;
		query = String.format(query, newIngredient.getName(), newIngredient.getQuantity(),
				newIngredient.getIngredientMeasurementType().getAbbrev(), recipeName);

		return responseFromQuery(query, Utilities.ResponseCodes.SUCCESS, Utilities.ResponseCodes.FAILURE);
	}

	/**
	 * Mock add recipe Step
	 * 
	 * @param step       the new Step
	 * @param recipeName the reciep name
	 * @return true if successful
	 */
	private static Response mockUpdateRecipeStep(String step, String recipeName) {
		String query = Utilities.SQLConstants.INSERT_STEP_FOR_RECIPE;
		query = String.format(query, step, recipeName, LoginManager.getUsername());

		return responseFromQuery(query, Utilities.ResponseCodes.SUCCESS, Utilities.ResponseCodes.FAILURE);
	}

	/**
	 * Mock remove user ingredient.
	 *
	 * @param username         the username to remove from
	 * @param removeIngredient the remove ingredient
	 * @return true, if successful
	 */
	private static Response mockRemoveUserIngredient(String username, Ingredient removeIngredient) {
		String query = Utilities.SQLConstants.REMOVE_INGREDIENTS_FOR_USER;
		query = String.format(query, removeIngredient.getName(), removeIngredient.getQuantity(),
				removeIngredient.getIngredientMeasurementType().getAbbrev(), username);

		return responseFromQuery(query, Utilities.ResponseCodes.SUCCESS, Utilities.ResponseCodes.FAILURE);
	}

	/**
	 * Mock remove recipe ingredient.
	 *
	 * @param removeIngredient the remove ingredient
	 * @param recipeName       the recipe name
	 * @return true, if successful
	 */
	private static Response mockRemoveRecipeIngredient(Ingredient removeIngredient, String recipeName) {
		String query = Utilities.SQLConstants.REMOVE_INGREDIENTS_FOR_RECIPE;
		query = String.format(query, removeIngredient.getName(), removeIngredient.getQuantity(),
				removeIngredient.getIngredientMeasurementType().getAbbrev(), recipeName);

		return responseFromQuery(query, Utilities.ResponseCodes.SUCCESS, Utilities.ResponseCodes.FAILURE);
	}

	/**
	 * Mock load all user ingredients.
	 *
	 * @param username the username to load
	 * @return the list
	 */
	private static IngredientResponse mockLoadAllUserIngredients(String username) {
		String query = Utilities.SQLConstants.SELECT_INGREDIENTS_FOR_USER;
		query = String.format(query, username);

		IngredientResponse response = new IngredientResponse();
		response.setIngredients(getIngredients(query));
		return response;
	}

	/**
	 * Mock load all recipe ingredients.
	 *
	 * @param recipeName the recipe name
	 * @return the list
	 */
	private static IngredientResponse mockLoadAllRecipeIngredients(String recipeName) {
		String query = Utilities.SQLConstants.SELECT_INGREDIENTS_FOR_USER_RECIPE;
		query = String.format(query, recipeName);

		IngredientResponse response = new IngredientResponse();
		response.setIngredients(getIngredients(query));

		return response;
	}

	/**
	 * Gets the ingredients.
	 *
	 * @param query the query
	 * @return the ingredients
	 */
	private static List<Ingredient> getIngredients(String query) {
		ArrayList<Object[]> rows = retreiveDataSQL(query);
		List<Ingredient> ingredients = new ArrayList<Ingredient>();

		formatIngredients(ingredients, rows);

		return ingredients;
	}

	/**
	 * Format ingredients.
	 *
	 * @param ingredientsResponse the ingredients response
	 * @param rows                the rows
	 */
	private static void formatIngredients(List<Ingredient> ingredientsResponse, ArrayList<Object[]> rows) {
		for (Object[] row : rows) {
			String name = (String) row[0];
			int quantity = (int) row[1];
			String measurementAbbrev = (String) row[2];

			ingredientsResponse.add(new Ingredient(name, quantity, Measurement.of(measurementAbbrev)));
		}
	}

	/**
	 * Mock does ingredient exist.
	 *
	 * @param username   the username to check
	 * @param ingredient the ingredient
	 * @return true, if successful
	 */
	private static Response mockDoesIngredientExist(String username, Ingredient ingredient) {
		String query = Utilities.SQLConstants.SELECT_SPECIFIC_INGREDIENTS;
		query = String.format(query, ingredient.getName(), ingredient.getQuantity(),
				ingredient.getIngredientMeasurementType().getAbbrev(), username);

		Response response = new Response();
		if (retreiveDataSQL(query).size() >= 1) {
			response.setCode(Integer.toString(Utilities.ResponseCodes.EXISTS));
		} else {
			response.setCode(Integer.toString(Utilities.ResponseCodes.FAILURE));
		}

		return response;
	}

	/**
	 * Mock does ingredient exist.
	 *
	 * @param ingredient The ingredient.
	 * @param recipeName The name of the recipe.
	 * @return true, if successful
	 */
	private static Response mockDoesRecipeIngredientExist(Ingredient ingredient, String recipeName) {
		String query = Utilities.SQLConstants.SELECT_SPECIFIC_INGREDIENTS_RECIPE;
		query = String.format(query, ingredient.getName(), ingredient.getQuantity(),
				ingredient.getIngredientMeasurementType().getAbbrev(), LoginManager.getUsername(), recipeName);

		Response response = new Response();
		if (retreiveDataSQL(query).size() >= 1) {
			response.setCode(Integer.toString(Utilities.ResponseCodes.EXISTS));
		} else {
			response.setCode(Integer.toString(Utilities.ResponseCodes.FAILURE));
		}

		return response;
	}

	/**
	 * Mock load all user recipes.
	 *
	 * @return the list
	 */
	private static RecipeResponse mockLoadAllUserRecipes() {
		String query = Utilities.SQLConstants.SELECT_USERS_RECIPES;

		ArrayList<Object[]> response;
		response = ConnectionManager.retreiveDataSQL(String.format(query, LoginManager.getUsername()));

		RecipeResponse recipes = new RecipeResponse();
		recipes.setRecipes(formatRecipes(response));

		return recipes;
	}

	/**
	 * Format recipes.
	 *
	 * @param response the response
	 * @return the list
	 */
	private static List<Recipe> formatRecipes(ArrayList<Object[]> response) {
		List<Recipe> recipes = new ArrayList<Recipe>();
		for (Object[] curr : response) {
			String recipeName = (String) curr[0];
			String recipeDescription = (String) curr[2];
			String recipeTotalTime = (String) curr[3];
			String recipeSteps = (String) curr[4];
			String hours = recipeTotalTime.split(":")[0];
			String minutes = recipeTotalTime.split(":")[1];

			Recipe newRecipe = new Recipe(recipeName, recipeDescription, hours, minutes);

			newRecipe.setRecipeSteps(recipeSteps);
			recipes.add(newRecipe);
		}
		return recipes;
	}

	/**
	 * Adds a recipe for a user.
	 * 
	 * @param username the username to add to
	 * @param recipe   the recipe to add
	 * @return true, if successful
	 */
	private static Response mockAddRecipeForUser(String username, Recipe recipe) {
		String query = Utilities.SQLConstants.INSERT_RECIPE_FOR_USER;
		query = String.format(query, recipe.getRecipeName(), username, recipe.getRecipeDescription(),
				recipe.getRecipeTotalTime(), recipe.getRecipeSteps());

		return responseFromQuery(query, Utilities.ResponseCodes.SUCCESS, Utilities.ResponseCodes.FAILURE);
	}

	/**
	 * Adds a recipe for a user.
	 * 
	 * @param recipe the recipe to add
	 * @return true, if successful
	 */
	private static Response mockRemoveRecipeForUser(Recipe recipe) {
		String query = Utilities.SQLConstants.DELETE_RECIPE_FOR_USER;
		query = String.format(query, recipe.getRecipeName(), LoginManager.getUsername());

		return responseFromQuery(query, Utilities.ResponseCodes.SUCCESS, Utilities.ResponseCodes.FAILURE);
	}

	/**
	 * Load the connection to the server.
	 *
	 * @author Steven Kight
	 * @version Spring 2023
	 * @return The connection to the database if available
	 * @throws SQLException the SQL exception
	 */
	private static Connection connectDatabase() throws SQLException {
		String databaseFile = System.getProperty("user.dir") + "/server/sqlite/" + SQLConstants.DATABASE_DB;

		Connection connection = null;

		connection = DriverManager.getConnection("jdbc:sqlite:/" + databaseFile);

		return connection;
	}

	/**
	 * Executes an SQL statement on the connection.
	 *
	 * @author Steven Kight
	 * @version Spring 2023
	 * @param sql The string SQL statement to execute
	 * @return A list of rows with the values within being objects.
	 * @throws SQLException the SQL exception
	 */
	public static ArrayList<Object[]> retreiveDataSQL(String sql) {

		try (Connection connection = connectDatabase()) {

			Statement stmt = connection.createStatement();
			ResultSet rs = stmt.executeQuery(sql);

			int columnCount = rs.getMetaData().getColumnCount();
			ArrayList<Object[]> rows = new ArrayList<Object[]>();

			while (rs.next()) {
				Object[] row = new Object[columnCount];
				for (int index = 1; index <= columnCount; index++) {
					row[index - 1] = getColumn(index, rs);
				}

				rows.add(row);
			}

			return rows;
		} catch (SQLException exception) {
			exception.printStackTrace();
			return null;
		}
	}

	/**
	 * Executes an SQL statement that inserts, deletes, or alters data on the
	 * connection.
	 *
	 * @author Steven Kight
	 * @version Spring 2023
	 * @param sql The string SQL statement to execute
	 * @return True if the operation is completed, false otherwise
	 * @throws SQLException the SQL exception
	 */
	public static boolean alterDataSQL(String sql) throws SQLException {

		try (Connection connection = connectDatabase(); PreparedStatement stmt = connection.prepareStatement(sql);) {
			stmt.executeUpdate();
			return true;
		}
	}

	/**
	 * Run alter command.
	 *
	 * @param query the query
	 * @return true, if successful
	 */
	private static boolean runAlterCommand(String query) {
		try {
			return ConnectionManager.alterDataSQL(query);
		} catch (SQLException exception) {
			return false;
		}
	}

	/**
	 * Run alter command.
	 *
	 * @param query   the query
	 * @param codeOne the code if true
	 * @param codeTwo the code if false
	 * @return true, if successful
	 */
	private static Response responseFromQuery(String query, int codeOne, int codeTwo) {
		Response response = new Response();

		if (runAlterCommand(query)) {
			response.setCode(Integer.toString(codeOne));
		} else {
			response.setCode(Integer.toString(codeTwo));
		}

		return response;
	}

	/**
	 * Gets the column.
	 *
	 * @param columnNumber the column number
	 * @param rs           the rs
	 * @return the column
	 * @throws SQLException the SQL exception
	 */
	private static Object getColumn(int columnNumber, ResultSet rs) throws SQLException {
		Object result = null;

		ResultSetMetaData rsmd = rs.getMetaData();
		int type = rsmd.getColumnType(columnNumber);

		switch (type) {
		case Types.INTEGER:
			result = rs.getInt(columnNumber);
			break;

		default:
			result = rs.getString(columnNumber);
			break;
		}

		return result;
	}

}
