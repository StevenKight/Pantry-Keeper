package edu.westga.cs3212.pantrykeeper.test.server;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.Measurement;
import edu.westga.cs3212.pantrykeeper.model.Utilities;
import edu.westga.cs3212.pantrykeeper.server.IngredientRequest;

class TestIngredientRequest {

	@Test
	void testValidRequest() {
		IngredientRequest test = new IngredientRequest();

		Ingredient testIngredient = new Ingredient("Test", 12, Measurement.GRAM);
		test.setIngredient(testIngredient);
		test.setRecipe("Recipe");
		test.setType(Integer.toString(Utilities.ResponseCodes.AUTHORIZED));
		test.setUser("t");

		assertAll(() -> {
			assertEquals(testIngredient, test.getIngredient());
			assertEquals("Recipe", test.getRecipe());
			assertEquals(Integer.toString(Utilities.ResponseCodes.AUTHORIZED), test.getType());
			assertEquals("t", test.getUser());
		});
	}

}
