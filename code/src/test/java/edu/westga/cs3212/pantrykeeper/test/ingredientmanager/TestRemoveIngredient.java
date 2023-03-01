package edu.westga.cs3212.pantrykeeper.test.ingredientmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.IngredientManager;
import edu.westga.cs3212.pantrykeeper.model.Measurement;

class TestRemoveIngredient {

	@BeforeEach
	void setUpBeforeClass() throws Exception {
		IngredientManager.loadUser("Test");
	}

	@AfterEach
	void tearDown() throws Exception {
		IngredientManager.clear();
	}
	
	@Test
	void testNullIngredient() {
		try {
			assertFalse(IngredientManager.removeIngredient(null));
			assertEquals(0, IngredientManager.getIngredients().size());
		} catch (SQLException e) {
			fail("SQLException thrown.");
		}
	}

	@Test
	void testRemoveOneIngredient() {
		Ingredient testOne = new Ingredient("Test", 3, Measurement.QUANTITY);
		
		try {
			IngredientManager.addIngredient(testOne);
			assertTrue(IngredientManager.removeIngredient(testOne));
			assertEquals(0, IngredientManager.getIngredients().size());
		} catch (SQLException e) {
			fail("SQLException thrown.");
		}
	}
	
	@Test
	void testRemoveTwoIngredients() {
		Ingredient testOne = new Ingredient("Test", 3, Measurement.QUANTITY);
		Ingredient testTwo = new Ingredient("Test", 3, Measurement.QUANTITY);
		
		try {
			IngredientManager.addIngredient(testOne);
			IngredientManager.addIngredient(testTwo);
			assertTrue(IngredientManager.removeIngredient(testOne));
			assertTrue(IngredientManager.removeIngredient(testTwo));
			assertEquals(0, IngredientManager.getIngredients().size());
		} catch (SQLException e) {
			fail("SQLException thrown.");
		}
	}
	
	@Test
	void testRemoveFourIngredients() {
		Ingredient testOne = new Ingredient("Test", 3, Measurement.QUANTITY);
		Ingredient testTwo = new Ingredient("Test", 3, Measurement.QUANTITY);
		Ingredient testThree = new Ingredient("Test", 3, Measurement.QUANTITY);
		Ingredient testFour = new Ingredient("Test", 3, Measurement.QUANTITY);
		
		try {
			IngredientManager.addIngredient(testOne);
			IngredientManager.addIngredient(testTwo);
			IngredientManager.addIngredient(testThree);
			IngredientManager.addIngredient(testFour);
			
			assertTrue(IngredientManager.removeIngredient(testOne));
			assertTrue(IngredientManager.removeIngredient(testTwo));
			assertTrue(IngredientManager.removeIngredient(testThree));
			assertTrue(IngredientManager.removeIngredient(testFour));
			assertEquals(0, IngredientManager.getIngredients().size());
		} catch (SQLException e) {
			fail("SQLException thrown.");
		}
	}

}
