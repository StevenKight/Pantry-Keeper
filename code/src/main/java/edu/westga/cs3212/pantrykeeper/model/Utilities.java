package edu.westga.cs3212.pantrykeeper.model;

/**
 * The Utilities class
 * 
 * @author Garrett Brenner, Gavin Coppola, Steven Kight
 * @version Spring 2023
 *
 */
public class Utilities {
	/**
	 * All App fxml constants
	 * 
	 * @author Gavin Coppola
	 * @version Spring 2023
	 */
	public static final class AppConstants {

		public static final String WINDOW_TITLE = "Pantry Keeper";

		public static final String PASSWORD_REQUIREMENTS_REGEX = "((?=.*\\d)(?=.*[a-z])(?=.*[A-Z]).{8,12})";
		public static final String LOGIN_FXML = "view/Login.fxml";

		public static final String MAIN_GUI_FXML = "view/MainPage.fxml";
		public static final String CREATE_ACCOUNT_FXML = "view/CreateAccountPage.fxml";
		public static final String ADD_GUI_FXML = "view/AddPage.fxml";
		public static final String VIEW_RECIPE_FXML = "view/RecipeViewPage.fxml";

		public static final String RECIPE_CONTROL_FXML = "../view/RecipeControl.fxml";
		
		public static final String SHOPPING_USERNAME = LoginManager.getUsername() + "_Shopping";

		public static final double RECIPE_ROW_HEIGHT = 300.0;
		public static final double RECIPE_SPACING = 35.0;
		public static final double RECIPES_PER_ROW = 3.0;
	}

	/**
	 * All SQL statements
	 * 
	 * @author Gavin Coppola and Steven Kight
	 * @version Spring 2023
	 */
	public static final class SQLConstants {

		// Local DB File
		public static final String DATABASE_DB = "PantryKeeper.db";

		// Login system
		public static final String SELECT_ALL_USERS = "SELECT * FROM Users";
		public static final String SELECT_SPECIFIC_USER = "SELECT Username FROM Users WHERE Username = \"%s\"";
		public static final String INSERT_USER = "INSERT INTO Users(username, userPassword) VALUES (\"%1$s\", \"%2$s\")";

		// Ingredients system
		public static final String SELECT_INGREDIENTS_FOR_USER = "SELECT ingredientName, quantity, ingredientType FROM Ingredients WHERE username = \"%s\"";
		public static final String SELECT_INGREDIENTS_FOR_USER_RECIPE = "SELECT ingredientName, quantity, ingredientType FROM Ingredients WHERE recipename = \"%1$s\"";
		public static final String SELECT_SPECIFIC_INGREDIENTS = "SELECT ingredientName, quantity, ingredientType FROM Ingredients WHERE ingredientName = \"%1$s\" AND quantity = %2$s AND ingredientType = \"%3$s\" AND username = \"%4$s\"";
		public static final String SELECT_SPECIFIC_INGREDIENTS_RECIPE = "SELECT ingredientName, quantity, ingredientType FROM Ingredients WHERE ingredientName = \"%1$s\" AND quantity = %2$s AND ingredientType = \"%3$s\" AND username = \"%4$s\" AND recipename = \"%5$s\"";
		public static final String INSERT_INGREDIENTS_FOR_USER = "INSERT INTO Ingredients(ingredientName, quantity, ingredientType, username) VALUES (\"%1$s\",%2$s,\"%3$s\",\"%4$s\")";
		public static final String INSERT_INGREDIENTS_FOR_RECIPE = "INSERT INTO Ingredients(ingredientName, quantity, ingredientType, recipename) VALUES (\"%1$s\",%2$s,\"%3$s\",\"%4$s\")";
		public static final String REMOVE_INGREDIENTS_FOR_USER = "DELETE FROM Ingredients WHERE ingredientName=\"%1$s\" AND quantity=%2$s AND ingredientType=\"%3$s\" AND username=\"%4$s\"";
		public static final String REMOVE_INGREDIENTS_FOR_RECIPE = "DELETE FROM Ingredients WHERE ingredientName=\"%1$s\" AND quantity=%2$s AND ingredientType=\"%3$s\" AND recipename=\"%4$s\"";
		public static final String DELETE_TEST_INGREDIENTS = "DELETE FROM Ingredients WHERE username=\"t\" OR recipename=\"testRecipe\" OR recipename LIKE \"%Test Recipe%\"";

		// Recipes System
		public static final String SELECT_USERS_RECIPES = "SELECT * from Recipes WHERE username=\"%s\"";
		public static final String INSERT_RECIPE_FOR_USER = "INSERT INTO Recipes(recipename, username, recipeDescription, recipeTotalTime, recipeSteps) VALUES (\"%1$s\",\"%2$s\",\"%3$s\",\"%4$s\",\"%5$s\")";
		public static final String DELETE_RECIPE_FOR_USER = "DELETE FROM Recipes WHERE recipename=\"%1$s\" AND username=\"%2$s\"";
		public static final String INSERT_STEP_FOR_RECIPE = "UPDATE recipes set recipesteps = \"%1$s\" where recipename = \"%2$s\" and username = \"%3$s\";";
		public static final String DELETE_TEST_RECIPES = "DELETE FROM Recipes WHERE username=\"t\"";
	}

	/**
	 * All response codes
	 * 
	 * @author Gavin Coppola
	 * @version Spring 2023
	 */

	public static final class ResponseCodes {
		public static final int AUTHORIZED = 200;
		public static final int SUCCESS = 201;
		public static final int EXISTS = 300;
		public static final int FAILURE = 400;
		public static final int UNAUTHORIZED = 401;
		public static final int INFO_NOT_FOUND = 404;
		public static final int SERVER_ERROR = 500;

	}

	/**
	 * All response codes
	 * 
	 * @author Gavin Coppola
	 * @version Spring 2023
	 */

	public static final class RequestTypes {
		public static final String AUTHORIZE = "authorize";
		public static final String CHECK_USER = "checkuser";
		public static final String CREATE_USER = "createuser";
		public static final String GET_INGREDIENTS = "getingredients";
		public static final String ADD_INGREDIENT = "addingredient";
		public static final String CHECK_INGREDIENT = "checkingredient";
		public static final String GET_RECIPES = "getrecipes";
		public static final String GET_RECIPE_INGREDIENTS = "getrecipeingredients";
		public static final String ADD_RECIPE_INGREDIENT = "addrecipeingredient";
		public static final String REMOVE_RECIPE_INGREDIENT = "removerecipeingredient";
		public static final String REMOVE_USER_INGREDIENT = "removeuseringredient";
		public static final String CHECK_RECIPE_INGREDIENT = "checkrecipeingredient";
		public static final String ALTER_RECIPE_STEP = "alterrecipestep";
		public static final String ADD_RECIPE = "addrecipe";
		public static final String REMOVE_RECIPE = "removerecipe";

	}

	/**
	 * All Error Messages
	 * 
	 * @author Team 3
	 * @version Spring 2023
	 */
	public static final class ExceptionMessages {

		public static final String PASSWORD_MATCH_ERROR = "Passwords do not match!";
		public static final String PASSWORD_REQUIREMENTS_ERROR = "Password does not meet requirements.";
		public static final String USERNAME_ERROR_HEADER = "Username Error";
		public static final String USERNAME_ERROR_TITLE = "Username already exists.";
		public static final String USERNAME_ERROR_MESSAGE = "Please choose a new username.";
		public static final String NULL_INGREDIENT_NAME = "Ingredient name cannot be null.";
		public static final String BLANK_OR_EMPTY_INGREDIENT_NAME = "Ingredient name cannot be empty or blank";
		public static final String QUANTITY_BELOW_ZERO = "Ingredient quantity cannot be below zero.";
		public static final String NULL_INGREDIENT_MESUMENT_TYPE = "Ingredient type cannot be null.";
		public static final String NULL_RECIPE_NAME = "Recipe name cannot be null.";
		public static final String BLANK_OR_EMPTY_RECIPE_NAME = "Recipe name cannot be empty.";
		public static final String NULL_RECIPE_DESCRIPTION = "Recipe description cannot be null.";
		public static final String NULL_RECIPE_STEPS = "Recipe steps cannot be null.";
		public static final String NULL_STEP_ERROR = "Step cannot be null";
		public static final String BLANK_OR_EMPTY_STEP_ERROR = "Step cannot be blank or empty";
		public static final String NULL_INGREDIENT_MANAGER = "Ingredient manger cannot be null.";
	}
}
