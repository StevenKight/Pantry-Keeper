package edu.westga.cs3212.pantrykeeper.test.recipemanager;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.IngredientManager;
import edu.westga.cs3212.pantrykeeper.model.LoginManager;
import edu.westga.cs3212.pantrykeeper.model.Measurement;
import edu.westga.cs3212.pantrykeeper.model.Recipe;
import edu.westga.cs3212.pantrykeeper.model.RecipeManager;
import edu.westga.cs3212.pantrykeeper.model.Utilities;

class TestLoadMakability {

	private static final String query = Utilities.SQLConstants.INSERT_RECIPE_FOR_USER;
	private IngredientManager testPantry;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.setCommunicationServer();
		ConnectionManager.enableTesting();
	}

	@BeforeEach
	void setUpBeforeEach() throws Exception {
		LoginManager.authorizeUser("t", "t");

		this.testPantry = new IngredientManager(LoginManager.getUsername());
		this.testPantry.addIngredient(new Ingredient("Salt", 12, Measurement.OUNCE));
		this.testPantry.addIngredient(new Ingredient("Pepper", 12, Measurement.OUNCE));
	}

	@AfterEach
	void tearDown() throws Exception {
		LoginManager.loggout();
		ConnectionManager.alterDataSQL(Utilities.SQLConstants.DELETE_TEST_INGREDIENTS);
		ConnectionManager.alterDataSQL(Utilities.SQLConstants.DELETE_TEST_RECIPES);
	}

	@Test
	void testLoadOneMakeableRecipe() throws Exception {
		ConnectionManager
				.alterDataSQL(String.format(query, "Makeable Test Recipe", "t", "Description", "00:00", "Steps"));
		IngredientManager recipe = new IngredientManager(LoginManager.getUsername(), "Makeable Test Recipe");
		recipe.addIngredient(new Ingredient("Salt", 12, Measurement.OUNCE));
		recipe.addIngredient(new Ingredient("Pepper", 12, Measurement.OUNCE));

		RecipeManager test = new RecipeManager();
		test.loadMakability(this.testPantry);

		for (Recipe currentRecipe : test.getRecipes()) {
			assertEquals(1, currentRecipe.getIsMakable());
		}
	}

	@Test
	void testLoadTwoMakeableRecipes() throws Exception {
		ConnectionManager
				.alterDataSQL(String.format(query, "Makeable Test Recipe One", "t", "Description", "00:00", "Steps"));
		ConnectionManager
				.alterDataSQL(String.format(query, "Makeable Test Recipe Two", "t", "Description", "00:00", "Steps"));
		IngredientManager recipeOne = new IngredientManager(LoginManager.getUsername(), "Makeable Test Recipe One");
		IngredientManager recipeTwo = new IngredientManager(LoginManager.getUsername(), "Makeable Test Recipe Two");
		recipeOne.addIngredient(new Ingredient("Salt", 12, Measurement.OUNCE));
		recipeOne.addIngredient(new Ingredient("Pepper", 12, Measurement.OUNCE));
		recipeTwo.addIngredient(new Ingredient("Salt", 12, Measurement.OUNCE));
		recipeTwo.addIngredient(new Ingredient("Pepper", 12, Measurement.OUNCE));

		RecipeManager test = new RecipeManager();
		test.loadMakability(this.testPantry);

		for (Recipe currentRecipe : test.getRecipes()) {
			assertEquals(1, currentRecipe.getIsMakable());
		}
	}

	@Test
	void testLoadOnePossibleRecipe() throws Exception {
		ConnectionManager
				.alterDataSQL(String.format(query, "Possible Test Recipe", "t", "Description", "00:00", "Steps"));
		IngredientManager recipe = new IngredientManager(LoginManager.getUsername(), "Possible Test Recipe");
		recipe.addIngredient(new Ingredient("Salt", 12, Measurement.OUNCE));
		recipe.addIngredient(new Ingredient("Sugar", 12, Measurement.OUNCE));

		RecipeManager test = new RecipeManager();
		test.loadMakability(this.testPantry);

		for (Recipe currentRecipe : test.getRecipes()) {
			assertEquals(0, currentRecipe.getIsMakable());
		}
	}

	@Test
	void testLoadTwoPossibleRecipes() throws Exception {
		ConnectionManager
				.alterDataSQL(String.format(query, "Possible Test Recipe One", "t", "Description", "00:00", "Steps"));
		ConnectionManager
				.alterDataSQL(String.format(query, "Possible Test Recipe Two", "t", "Description", "00:00", "Steps"));
		IngredientManager recipeOne = new IngredientManager(LoginManager.getUsername(), "Possible Test Recipe One");
		IngredientManager recipeTwo = new IngredientManager(LoginManager.getUsername(), "Possible Test Recipe Two");
		recipeOne.addIngredient(new Ingredient("Salt", 12, Measurement.OUNCE));
		recipeOne.addIngredient(new Ingredient("Sugar", 12, Measurement.OUNCE));
		recipeTwo.addIngredient(new Ingredient("Salt", 12, Measurement.OUNCE));
		recipeTwo.addIngredient(new Ingredient("Sugar", 12, Measurement.OUNCE));

		RecipeManager test = new RecipeManager();
		test.loadMakability(this.testPantry);

		for (Recipe currentRecipe : test.getRecipes()) {
			assertEquals(0, currentRecipe.getIsMakable());
		}
	}

	@Test
	void testLoadOneNotPossibleRecipe() throws Exception {
		ConnectionManager
				.alterDataSQL(String.format(query, "Not Possible Test Recipe", "t", "Description", "00:00", "Steps"));
		IngredientManager recipe = new IngredientManager(LoginManager.getUsername(), "Not Possible Test Recipe");
		recipe.addIngredient(new Ingredient("Flour", 12, Measurement.OUNCE));
		recipe.addIngredient(new Ingredient("Sugar", 12, Measurement.OUNCE));

		RecipeManager test = new RecipeManager();
		test.loadMakability(this.testPantry);

		assertEquals(2, test.getRecipes().get(0).getIngredients().getIngredients().size());

		for (Recipe currentRecipe : test.getRecipes()) {
			assertEquals(-1, currentRecipe.getIsMakable());
		}
	}

	@Test
	void testLoadTwoNotPossibleRecipes() throws Exception {
		ConnectionManager.alterDataSQL(
				String.format(query, "Not Possible Test Recipe One", "t", "Description", "00:00", "Steps"));
		ConnectionManager.alterDataSQL(
				String.format(query, "Not Possible Test Recipe Two", "t", "Description", "00:00", "Steps"));
		IngredientManager recipeOne = new IngredientManager(LoginManager.getUsername(), "Not Possible Test Recipe One");
		IngredientManager recipeTwo = new IngredientManager(LoginManager.getUsername(), "Not Possible Test Recipe Two");
		recipeOne.addIngredient(new Ingredient("Flour", 12, Measurement.OUNCE));
		recipeOne.addIngredient(new Ingredient("Sugar", 12, Measurement.OUNCE));
		recipeTwo.addIngredient(new Ingredient("Flour", 12, Measurement.OUNCE));
		recipeTwo.addIngredient(new Ingredient("Sugar", 12, Measurement.OUNCE));

		RecipeManager test = new RecipeManager();
		test.loadMakability(this.testPantry);

		for (Recipe currentRecipe : test.getRecipes()) {
			assertEquals(-1, currentRecipe.getIsMakable());
		}
	}

}
