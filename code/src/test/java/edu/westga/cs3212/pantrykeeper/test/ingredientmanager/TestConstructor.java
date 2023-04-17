package edu.westga.cs3212.pantrykeeper.test.ingredientmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.IngredientManager;
import edu.westga.cs3212.pantrykeeper.model.LoginManager;
import edu.westga.cs3212.pantrykeeper.model.Measurement;
import edu.westga.cs3212.pantrykeeper.model.Utilities;

class TestConstructor {

	private final String invalidInsertQuery = String.format(Utilities.SQLConstants.INSERT_INGREDIENTS_FOR_USER,
			"Test Ingredient", "3", "test", "t");

	private final String validInsertQuery = String.format(Utilities.SQLConstants.INSERT_INGREDIENTS_FOR_USER,
			"Test Ingredient", "3", "quant.", "t");

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.setCommunicationServer();
		ConnectionManager.enableTesting();
	}

	@AfterEach
	void tearDown() throws Exception {
		LoginManager.loggout();
		ConnectionManager.alterDataSQL(Utilities.SQLConstants.DELETE_TEST_INGREDIENTS);
	}

	@Test
	void testLoadInvalidMeasurementIngredients() throws SQLException {
		ConnectionManager.alterDataSQL(this.invalidInsertQuery);

		LoginManager.authorizeUser("t", "t");

		assertThrows(IllegalArgumentException.class, () -> new IngredientManager(LoginManager.getUsername()));
	}

	@Test
	void testLoadNoIngredients() throws SQLException {
		LoginManager.authorizeUser("t", "t");
		IngredientManager test = new IngredientManager(LoginManager.getUsername());

		ArrayList<Ingredient> userData = test.getIngredients();

		assertEquals(0, userData.size());
	}

	@Test
	void testLoadOneIngredient() throws SQLException {
		this.validInsert(1);

		LoginManager.authorizeUser("t", "t");
		IngredientManager test = new IngredientManager(LoginManager.getUsername());

		ArrayList<Ingredient> userData = test.getIngredients();

		assertEquals(1, userData.size());
		this.testUserData(userData);
	}

	@Test
	void testLoadTwoIngredients() throws SQLException {
		this.validInsert(2);

		LoginManager.authorizeUser("t", "t");
		IngredientManager test = new IngredientManager(LoginManager.getUsername());

		ArrayList<Ingredient> userData = test.getIngredients();

		assertEquals(2, userData.size());
		this.testUserData(userData);
	}

	@Test
	void testLoadFourIngredients() throws SQLException {
		this.validInsert(4);

		LoginManager.authorizeUser("t", "t");
		IngredientManager test = new IngredientManager(LoginManager.getUsername());

		ArrayList<Ingredient> userData = test.getIngredients();

		assertEquals(4, userData.size());
		this.testUserData(userData);
	}

	private void testUserData(ArrayList<Ingredient> userData) {
		for (Ingredient current : userData) {
			assertEquals("Test Ingredient", current.getName());
			assertEquals(3, current.getQuantity());
			assertEquals(Measurement.QUANTITY, current.getIngredientMeasurementType());
		}
	}

	private void validInsert(int inserts) throws SQLException {
		for (int i = 0; i < inserts; i++) {
			ConnectionManager.alterDataSQL(this.validInsertQuery);
		}
	}

}
