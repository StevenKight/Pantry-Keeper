package edu.westga.cs3212.pantrykeeper.test.ingredientmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.opentest4j.MultipleFailuresError;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.IngredientManager;
import edu.westga.cs3212.pantrykeeper.model.LoginManager;
import edu.westga.cs3212.pantrykeeper.model.Measurement;

class TestRemoveIngredient {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.setCommunicationServer();
		ConnectionManager.enableTesting();
	}

	@BeforeEach
	void setUpBeforeEach() throws Exception {
		LoginManager.authorizeUser("t", "t");
	}

	@Test
	void testNullIngredient() {
		IngredientManager test = new IngredientManager(LoginManager.getUsername());

		try {
			assertFalse(test.removeIngredient(null));
			assertEquals(0, test.getIngredients().size());
		} catch (SQLException e) {
			fail("SQLException thrown.");
		}
	}

	@Test
	void testRemoveOneUserIngredient() {
		IngredientManager test = new IngredientManager(LoginManager.getUsername());

		try {
			testRemove(test, 1);
		} catch (SQLException e) {
			fail("SQLException thrown.");
		}
	}

	@Test
	void testRemoveTwoUserIngredients() {
		IngredientManager test = new IngredientManager(LoginManager.getUsername());

		try {
			testRemove(test, 2);
		} catch (SQLException e) {
			fail("SQLException thrown.");
		}
	}

	@Test
	void testRemoveFourUserIngredients() {
		IngredientManager test = new IngredientManager(LoginManager.getUsername());

		try {
			testRemove(test, 4);
		} catch (SQLException e) {
			fail("SQLException thrown.");
		}
	}

	@Test
	void testRemoveOneRecipeIngredient() {
		IngredientManager test = new IngredientManager(LoginManager.getUsername(), "testRecipe");

		try {
			testRemove(test, 1);
		} catch (SQLException e) {
			fail("SQLException thrown.");
		}
	}

	@Test
	void testRemoveTwoRecipeIngredients() {
		IngredientManager test = new IngredientManager(LoginManager.getUsername(), "testRecipe");

		try {
			testRemove(test, 2);
		} catch (SQLException e) {
			fail("SQLException thrown.");
		}
	}

	@Test
	void testRemoveFourRecipeIngredients() {
		IngredientManager test = new IngredientManager(LoginManager.getUsername(), "testRecipe");

		try {
			testRemove(test, 4);
		} catch (SQLException e) {
			fail("SQLException thrown.");
		}
	}

	private void testRemove(IngredientManager test, int numberIngredients) throws MultipleFailuresError, SQLException {
		ArrayList<Ingredient> inserted = this.insertIngredients(test, numberIngredients);

		assertEquals(numberIngredients, test.getIngredients().size());

		for (Ingredient current : inserted) {
			assertTrue(test.removeIngredient(current));
		}

		assertEquals(0, test.getIngredients().size());
	}

	private ArrayList<Ingredient> insertIngredients(IngredientManager test, int numberIngredients)
			throws MultipleFailuresError {

		ArrayList<Ingredient> inserted = new ArrayList<Ingredient>();
		for (int i = 0; i < numberIngredients; i++) {
			String name = "Test " + i;
			Ingredient testIngredient = new Ingredient(name, 5, Measurement.QUANTITY);

			inserted.add(testIngredient);
			test.addIngredient(testIngredient);
		}

		return inserted;
	}

}
