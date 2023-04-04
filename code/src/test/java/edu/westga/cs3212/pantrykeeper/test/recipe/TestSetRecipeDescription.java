package edu.westga.cs3212.pantrykeeper.test.recipe;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.Recipe;

class TestSetRecipeDescription {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.setCommunicationServer();
		ConnectionManager.enableTesting();
	}

	@Test
	void testSetValidDescription() {
		Recipe recipe = new Recipe("Name", "Desc", "1", "00");
		recipe.setRecipeDescription("NewDesc");
		assertEquals("NewDesc", recipe.getRecipeDescription());
	}

	@Test
	void testSetNullDescription() {
		Recipe recipe = new Recipe("Name", "Desc", "1", "00");
		assertThrows(IllegalArgumentException.class, () -> {
			recipe.setRecipeDescription(null);
		});
	}
}
