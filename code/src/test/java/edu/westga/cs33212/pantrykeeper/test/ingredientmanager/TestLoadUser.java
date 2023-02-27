package edu.westga.cs33212.pantrykeeper.test.ingredientmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.IngredientManager;
import edu.westga.cs3212.pantrykeeper.model.Measurement;
import edu.westga.cs3212.pantrykeeper.model.Utilities;

class TestLoadUser {
	
	
	private final String invalidInsertQuery = String.format(Utilities.SQLConstants.INSERT_INGREDIENTS_FOR_USER, 
													"Test Ingredient", "3", "test", "Test");
	
	private final String validInsertQuery = String.format(Utilities.SQLConstants.INSERT_INGREDIENTS_FOR_USER, 
													"Test Ingredient", "3", "quant.", "Test");
	
	@AfterEach
	void tearDown() throws Exception {
		IngredientManager.clear();
		ConnectionManager.alterDataSQL(Utilities.SQLConstants.DELETE_TEST_INGREDIENTS);
	}
	
	@Test
	void testLoadInvalidMeasurementIngredients() throws SQLException {
		ConnectionManager.alterDataSQL(this.invalidInsertQuery);
		
		assertThrows(IllegalArgumentException.class, 
				() -> IngredientManager.loadUser("Test"));
	}

	@Test
	void testLoadNoIngredients() throws SQLException {
		ArrayList<Ingredient> userData = IngredientManager.loadUser("Test");
		
		assertEquals(0, userData.size());
	}
	
	@Test
	void testLoadOneIngredient() throws SQLException {
		ConnectionManager.alterDataSQL(this.validInsertQuery);
		
		ArrayList<Ingredient> userData = IngredientManager.loadUser("Test");
				
		assertEquals(1, userData.size());
		this.testUserData(userData);
	}
	
	@Test
	void testLoadTwoIngredients() throws SQLException {
		ConnectionManager.alterDataSQL(this.validInsertQuery);
		ConnectionManager.alterDataSQL(this.validInsertQuery);
		
		ArrayList<Ingredient> userData = IngredientManager.loadUser("Test");
				
		assertEquals(2, userData.size());
		this.testUserData(userData);
	}
	
	@Test
	void testLoadFourIngredients() throws SQLException {
		ConnectionManager.alterDataSQL(this.validInsertQuery);
		ConnectionManager.alterDataSQL(this.validInsertQuery);
		ConnectionManager.alterDataSQL(this.validInsertQuery);
		ConnectionManager.alterDataSQL(this.validInsertQuery);
		
		ArrayList<Ingredient> userData = IngredientManager.loadUser("Test");
		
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
	
	

}
