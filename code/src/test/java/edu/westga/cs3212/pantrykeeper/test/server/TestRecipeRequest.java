package edu.westga.cs3212.pantrykeeper.test.server;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.server.RecipeRequest;

class TestRecipeRequest {

	@Test
	void testValidRequest() {
		RecipeRequest test = new RecipeRequest();

		test.setUser("t");
		test.setRecipe("Recipe");
		test.setDescription("Test");
		test.setTime("11:00");
		test.setSteps("Steps");

		assertAll(() -> {
			assertEquals("t", test.getUser());
			assertEquals("Recipe", test.getRecipe());
			assertEquals("Test", test.getDescription());
			assertEquals("11:00", test.getTime());
			assertEquals("Steps", test.getSteps());
		});
	}

}
