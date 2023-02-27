package edu.westga.cs33212.pantrykeeper.test.ingredient;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.Measurement;

class TestSetQuantity {

	@Test
	void testSetQuantityBelowZero() {
		Ingredient testIngredient = new Ingredient("Test", 10, Measurement.OUNCE);
		assertThrows(IllegalArgumentException.class, () -> {
			testIngredient.setQuantity(-1);
		});
	}
	
	@Test
	void testSetQuantity() {
		Ingredient testIngredient = new Ingredient("Test", 10, Measurement.OUNCE);
		testIngredient.setQuantity(20);
		assertEquals(20, testIngredient.getQuantity());
	}
}
