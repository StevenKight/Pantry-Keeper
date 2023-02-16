package edu.westga.cs33212.pantrykeeper.test.ingredientmanager;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.IngredientManager;
import edu.westga.cs3212.pantrykeeper.model.Measurement;
import edu.westga.cs3212.pantrykeeper.model.Utilities;

class TestAddIngredient {

	@BeforeEach
	void setUpBeforeClass() throws Exception {
		IngredientManager.loadUser("Test");
	}

	@AfterEach
	void tearDown() throws Exception {
		IngredientManager.clear();
		ConnectionManager.alterDataSQL(Utilities.SQLConstants.DELETE_TEST_INGREDIENTS);
	}
	
	@Test
	void testNullIngredient() {
		assertThrows(NullPointerException.class,
				() -> IngredientManager.addIngredient(null));
	}

	@Test
	void testAddOneIngredient() {
		
		Ingredient test = new Ingredient("Test", 3, Measurement.QUANTITY);
		
		assertTrue(IngredientManager.addIngredient(test));
		assertEquals(1, IngredientManager.getIngredients().size());
		assertEquals(test, IngredientManager.getIngredients().get(0));
	}
	
	@Test
	void testAddTwoIngredients() {
		Ingredient testOne = new Ingredient("Test", 3, Measurement.QUANTITY);
		Ingredient testTwo = new Ingredient("Test", 3, Measurement.QUANTITY);
		
		assertTrue(IngredientManager.addIngredient(testOne));
		assertTrue(IngredientManager.addIngredient(testTwo));
		assertEquals(2, IngredientManager.getIngredients().size());
		assertEquals(testOne, IngredientManager.getIngredients().get(0));
		assertEquals(testTwo, IngredientManager.getIngredients().get(1));
	}
	
	@Test
	void testAddFourIngredients() {
		Ingredient testOne = new Ingredient("Test", 3, Measurement.QUANTITY);
		Ingredient testTwo = new Ingredient("Test", 3, Measurement.QUANTITY);
		Ingredient testThree = new Ingredient("Test", 3, Measurement.QUANTITY);
		Ingredient testFour = new Ingredient("Test", 3, Measurement.QUANTITY);
		
		assertTrue(IngredientManager.addIngredient(testOne));
		assertTrue(IngredientManager.addIngredient(testTwo));
		assertTrue(IngredientManager.addIngredient(testThree));
		assertTrue(IngredientManager.addIngredient(testFour));
		assertEquals(4, IngredientManager.getIngredients().size());
		assertEquals(testOne, IngredientManager.getIngredients().get(0));
		assertEquals(testTwo, IngredientManager.getIngredients().get(1));
		assertEquals(testThree, IngredientManager.getIngredients().get(2));
		assertEquals(testFour, IngredientManager.getIngredients().get(3));
	}

}
