package edu.westga.cs3212.pantrykeeper.test.ingredientmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.opentest4j.MultipleFailuresError;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.IngredientManager;
import edu.westga.cs3212.pantrykeeper.model.LoginManager;
import edu.westga.cs3212.pantrykeeper.model.Measurement;
import edu.westga.cs3212.pantrykeeper.model.Utilities;

class TestAddIngredient {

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
	void testNullIngredient() {
		IngredientManager test = new IngredientManager(LoginManager.getUsername());

		assertThrows(NullPointerException.class, () -> test.addIngredient(null));
	}

	@Test
	void testDuplicateIngredient() {
		IngredientManager test = new IngredientManager(LoginManager.getUsername());

		Ingredient testIngredient = new Ingredient("Test", 3, Measurement.QUANTITY);

		assertAll(() -> assertTrue(test.addIngredient(testIngredient)),
				() -> assertFalse(test.addIngredient(testIngredient)));
	}

	@Test
	void testAddOneUserIngredient() {
		IngredientManager test = new IngredientManager(LoginManager.getUsername());

		this.testIngredients(test, 1);
	}

	@Test
	void testAddTwoUserIngredients() {
		IngredientManager test = new IngredientManager(LoginManager.getUsername());

		this.testIngredients(test, 2);
	}

	@Test
	void testAddFourUserIngredients() {
		IngredientManager test = new IngredientManager(LoginManager.getUsername());

		this.testIngredients(test, 4);
	}

	@Test
	void testAddOneRecipeIngredient() {
		IngredientManager test = new IngredientManager(LoginManager.getUsername(), "testRecipe");

		this.testIngredients(test, 1);
	}

	@Test
	void testAddTwoRecipeIngredient() {
		IngredientManager test = new IngredientManager(LoginManager.getUsername(), "testRecipe");

		this.testIngredients(test, 2);
	}

	@Test
	void testAddFoutRecipeIngredient() {
		IngredientManager test = new IngredientManager(LoginManager.getUsername(), "testRecipe");

		this.testIngredients(test, 4);
	}

	private void testIngredients(IngredientManager test, int numberIngredients) throws MultipleFailuresError {

		ArrayList<Ingredient> expected = new ArrayList<Ingredient>();
		for (int i = 0; i < numberIngredients; i++) {
			String name = "Test " + i;
			Ingredient testIngredient = new Ingredient(name, 5, Measurement.QUANTITY);

			expected.add(testIngredient);
			assertTrue(test.addIngredient(testIngredient));
		}

		assertEquals(expected.size(), test.getIngredients().size());

		for (int i = 0; i < expected.size(); i++) {
			assertIngredients(expected.get(i), test.getIngredients().get(i));
		}
	}

	private static void assertIngredients(Ingredient expected, Ingredient actual) {
		assertAll(() -> assertEquals(expected.getName(), actual.getName()),
				() -> assertEquals(expected.getQuantity(), actual.getQuantity()),
				() -> assertEquals(expected.getIngredientMeasurementType(), actual.getIngredientMeasurementType()));
	}

}
