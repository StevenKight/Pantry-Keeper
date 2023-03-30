package edu.westga.cs3212.pantrykeeper.test.ingredient;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.Measurement;

class TestSetIngredientMeasurementType {

	@Test
	void testSetNullIngredientMeasurementType() {
		Ingredient testIngredient = new Ingredient("Name", 10, Measurement.GRAM);
		assertThrows(IllegalArgumentException.class, () -> {
			testIngredient.setIngredientMeasurementType(null);
		});
	}

	@Test
	void testSetIngredientMeasurementType() {
		Ingredient testIngredient = new Ingredient("Name", 10, Measurement.GRAM);
		testIngredient.setIngredientMeasurementType(Measurement.QUANTITY);
		assertEquals(Measurement.QUANTITY, testIngredient.getIngredientMeasurementType());
	}

}
