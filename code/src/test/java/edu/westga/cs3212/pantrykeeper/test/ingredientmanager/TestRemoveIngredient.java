package edu.westga.cs3212.pantrykeeper.test.ingredientmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.IngredientManager;
import edu.westga.cs3212.pantrykeeper.model.LoginManager;
import edu.westga.cs3212.pantrykeeper.model.Measurement;

class TestRemoveIngredient {
	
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
	
	@Test
	void testNullIngredient() {
		try {
			assertFalse(this.test.removeIngredient(null));
			assertEquals(0, this.test.getIngredients().size());
		} catch (SQLException e) {
			fail("SQLException thrown.");
		}
	}

	@Test
	void testRemoveOneIngredient() {
		Ingredient testOne = new Ingredient("Test", 3, Measurement.QUANTITY);
		
		try {
			this.test.addIngredient(testOne);
			assertTrue(this.test.removeIngredient(testOne));
			assertEquals(0, this.test.getIngredients().size());
		} catch (SQLException e) {
			fail("SQLException thrown.");
		}
	}
	
	@Test
	void testRemoveTwoIngredients() {
		Ingredient testOne = new Ingredient("Test", 3, Measurement.QUANTITY);
		Ingredient testTwo = new Ingredient("Test", 3, Measurement.QUANTITY);
		
		try {
			this.test.addIngredient(testOne);
			this.test.addIngredient(testTwo);
			assertTrue(this.test.removeIngredient(testOne));
			assertTrue(this.test.removeIngredient(testTwo));
			assertEquals(0, this.test.getIngredients().size());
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
			this.test.addIngredient(testOne);
			this.test.addIngredient(testTwo);
			this.test.addIngredient(testThree);
			this.test.addIngredient(testFour);
			
			assertTrue(this.test.removeIngredient(testOne));
			assertTrue(this.test.removeIngredient(testTwo));
			assertTrue(this.test.removeIngredient(testThree));
			assertTrue(this.test.removeIngredient(testFour));
			assertEquals(0, this.test.getIngredients().size());
		} catch (SQLException e) {
			fail("SQLException thrown.");
		}
	}

}
