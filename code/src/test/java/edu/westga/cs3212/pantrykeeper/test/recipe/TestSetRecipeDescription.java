package edu.westga.cs3212.pantrykeeper.test.recipe;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.Recipe;

class TestSetRecipeDescription {

	@Test
	void testSetValidDescription() {
		Recipe recipe = new Recipe("Name", "Desc", "1", "00", true);
		recipe.setRecipeDescription("NewDesc");
		assertEquals("NewDesc", recipe.getRecipeDescription());
	}
	
	@Test
	void testSetNullDescription() {
		Recipe recipe = new Recipe("Name", "Desc", "1", "00", true);
		assertThrows(IllegalArgumentException.class, ()->{
			recipe.setRecipeDescription(null);
		});
	}
}
