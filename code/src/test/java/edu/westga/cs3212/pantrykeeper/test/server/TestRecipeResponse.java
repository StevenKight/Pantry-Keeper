package edu.westga.cs3212.pantrykeeper.test.server;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.Recipe;
import edu.westga.cs3212.pantrykeeper.model.Utilities;
import edu.westga.cs3212.pantrykeeper.server.RecipeResponse;

class TestRecipeResponse {

	@Test
	void testValidResponse() {
		RecipeResponse test = new RecipeResponse();
		List<Recipe> list = new ArrayList<Recipe>();

		test.setCode(Integer.toString(Utilities.ResponseCodes.AUTHORIZED));
		test.setRecipes(list);

		assertAll(() -> {
			assertEquals(list, test.getRecipes());
			assertEquals(Integer.toString(Utilities.ResponseCodes.AUTHORIZED), test.getCode());
		});
	}

}
