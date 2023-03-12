package edu.westga.cs3212.pantrykeeper.test.ingredientmanager;

import org.junit.Test;

import edu.westga.cs3212.pantrykeeper.model.IngredientManager;

public class TestLoadIngredients {
//	@BeforeEach
//	void setUpBeforeClass() throws Exception {
//		IngredientManager.loadUser("t");
//	}
//
//	@AfterEach
//	void tearDown() throws Exception {
//		IngredientManager.clear();
//		ConnectionManager.alterDataSQL(Utilities.SQLConstants.DELETE_TEST_INGREDIENTS);
//	}

	@Test
	public void testLoadIngredient() throws Exception {
		IngredientManager.loadUser("t");
	}
}
