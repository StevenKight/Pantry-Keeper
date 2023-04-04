package edu.westga.cs3212.pantrykeeper.test.server;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.Measurement;
import edu.westga.cs3212.pantrykeeper.model.Utilities;
import edu.westga.cs3212.pantrykeeper.server.IngredientResponse;

class TestIngredientResponse {

	@Test
	void testValidResponse() {
		IngredientResponse test = new IngredientResponse();

		Ingredient testIngredient = new Ingredient("Test", 12, Measurement.GRAM);
		ArrayList<Ingredient> testList = new ArrayList<Ingredient>();
		testList.add(testIngredient);

		test.setCode(Integer.toString(Utilities.ResponseCodes.AUTHORIZED));
		test.setIngredients(testList);

		assertAll(() -> {
			assertEquals(testList, test.getIngredients());
			assertEquals(Integer.toString(Utilities.ResponseCodes.AUTHORIZED), test.getCode());
		});
	}

}
