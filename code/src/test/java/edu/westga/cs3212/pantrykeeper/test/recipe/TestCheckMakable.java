package edu.westga.cs3212.pantrykeeper.test.recipe;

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
import edu.westga.cs3212.pantrykeeper.model.Utilities;

class TestCheckMakable {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.setCommunicationServer();
		ConnectionManager.enableTesting();
	}

	@BeforeEach
	void setUpBeforeEach() throws Exception {
		LoginManager.authorizeUser("t", "t");
	}

	@AfterEach
	void tearDown() throws Exception {
		LoginManager.loggout();
		ConnectionManager.alterDataSQL(Utilities.SQLConstants.DELETE_TEST_INGREDIENTS);
	}

	@Test
	void testNullIngredientManager() {
		Recipe testRecipe = new Recipe("testRecipe", "Desc", null, null);
		assertThrows(IllegalArgumentException.class, () -> {
			testRecipe.checkMakable(null);
		});
	}

	@Test
	void testNoIngredientsCheckMakable() {
		Recipe testRecipe1 = new Recipe("testRecipe", "Desc", null, null);
		testRecipe1.getIngredients().addIngredient(new Ingredient("random", 2, Measurement.OUNCE));
		IngredientManager testManager1 = new IngredientManager(LoginManager.getUsername());
		testRecipe1.checkMakable(testManager1);
		assertEquals(-1, testRecipe1.getIsMakable());
	}

	@Test
	void testSomeIngredientsCheckMakable() {
		Recipe testRecipe2 = new Recipe("testRecipe", "Desc", null, null);
		Ingredient ingredient = new Ingredient("fish", 1, Measurement.OUNCE);
		testRecipe2.getIngredients().addIngredient(ingredient);
		testRecipe2.getIngredients().addIngredient(new Ingredient("oranges", 1, Measurement.OUNCE));
		IngredientManager testManager2 = new IngredientManager(LoginManager.getUsername());
		testManager2.addIngredient(ingredient);
		testRecipe2.checkMakable(testManager2);
		assertEquals(0, testRecipe2.getIsMakable());
	}

	@Test
	void testAllIngredientsCheckMakable() {
		Recipe testRecipe3 = new Recipe("testRecipe", "Desc", null, null);
		Ingredient testIngredient = new Ingredient("flavoring", 1, Measurement.OUNCE);
		testRecipe3.getIngredients().addIngredient(testIngredient);
		IngredientManager testManager3 = new IngredientManager(LoginManager.getUsername());
		testManager3.addIngredient(testIngredient);
		testRecipe3.checkMakable(testManager3);

		assertEquals(1, testRecipe3.getIsMakable());
	}
}
