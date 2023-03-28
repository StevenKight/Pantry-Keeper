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

class TestAddIngredient {
	
	private IngredientManager test;
	
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.enableTesting();
	}

	@BeforeEach
	void setUpBeforeEach() throws Exception {
		LoginManager.authorizeUser("t", "t");
		this.test = new IngredientManager();
	}

	@AfterEach
	void tearDown() throws Exception {
		LoginManager.loggout();
		ConnectionManager.alterDataSQL(Utilities.SQLConstants.DELETE_TEST_INGREDIENTS);
	}
	
	@Test
	void testNullIngredient() {
		assertThrows(NullPointerException.class,
				() -> this.test.addIngredient(null));
	}

	@Test
	void testAddOneIngredient() {
		Ingredient test = new Ingredient("Test", 3, Measurement.QUANTITY);
		
		assertTrue(this.test.addIngredient(test));
		assertEquals(1, this.test.getIngredients().size());
		assertIngredients(test, this.test.getIngredients().get(0));
	}
	
	@Test
	void testAddTwoIngredients() {
		Ingredient testOne = new Ingredient("Test1", 3, Measurement.QUANTITY);
		Ingredient testTwo = new Ingredient("Test2", 3, Measurement.QUANTITY);
		
		assertTrue(this.test.addIngredient(testOne));
		assertTrue(this.test.addIngredient(testTwo));
		assertEquals(2, this.test.getIngredients().size());
		assertIngredients(testOne, this.test.getIngredients().get(0));
		assertIngredients(testTwo, this.test.getIngredients().get(1));
	}
	
	@Test
	void testAddFourIngredients() {
		Ingredient testOne = new Ingredient("Test1", 3, Measurement.QUANTITY);
		Ingredient testTwo = new Ingredient("Test2", 3, Measurement.QUANTITY);
		Ingredient testThree = new Ingredient("Test3", 3, Measurement.QUANTITY);
		Ingredient testFour = new Ingredient("Test4", 3, Measurement.QUANTITY);
		
		assertTrue(this.test.addIngredient(testOne));
		assertTrue(this.test.addIngredient(testTwo));
		assertTrue(this.test.addIngredient(testThree));
		assertTrue(this.test.addIngredient(testFour));
		assertEquals(4, this.test.getIngredients().size());
		assertIngredients(testOne, this.test.getIngredients().get(0));
		assertIngredients(testTwo, this.test.getIngredients().get(1));
		assertIngredients(testThree, this.test.getIngredients().get(2));
		assertIngredients(testFour, this.test.getIngredients().get(3));
	}
	
	private static void assertIngredients(Ingredient expected, Ingredient actual) {
		assertEquals(expected.getName(), actual.getName());
		assertEquals(expected.getQuantity(), actual.getQuantity());
		assertEquals(expected.getIngredientMeasurementType(), actual.getIngredientMeasurementType());
	}

}
