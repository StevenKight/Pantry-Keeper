package edu.westga.cs3212.pantrykeeper.test.ingredientmanager;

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
import edu.westga.cs3212.pantrykeeper.model.Utilities;

class TestContains {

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
		this.testPantry.addIngredient(new Ingredient("Pepper", 9, Measurement.GRAM));
		this.testPantry.addIngredient(new Ingredient("Sugar", 26, Measurement.QUANTITY));
	}

	@AfterEach
	void tearDown() throws Exception {
		LoginManager.loggout();
		ConnectionManager.alterDataSQL(Utilities.SQLConstants.DELETE_TEST_INGREDIENTS);
	}

	@Test
	void testContainsAtIndexZero() {
		assertTrue(this.testPantry.contains(new Ingredient("Salt", 12, Measurement.OUNCE)));
	}

	@Test
	void testContainsAtIndexOne() {
		assertTrue(this.testPantry.contains(new Ingredient("Pepper", 9, Measurement.GRAM)));
	}

	@Test
	void testContainsAtIndexFour() {
		assertTrue(this.testPantry.contains(new Ingredient("Sugar", 26, Measurement.QUANTITY)));
	}

}
