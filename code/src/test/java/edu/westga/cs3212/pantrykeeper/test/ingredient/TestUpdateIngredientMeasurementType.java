package edu.westga.cs3212.pantrykeeper.test.ingredient;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.Measurement;

class TestUpdateIngredientMeasurementType {

	private static Ingredient test;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		test = new Ingredient("Test", 2, Measurement.OUNCE);
	}

	@Test
	void testValidMeasurementAbbrev() {
		test.setIngredientMeasurementString("gr.");

		test.updateIngredientMeasurementType();

		assertEquals(Measurement.GRAM, test.getIngredientMeasurementType());
	}

	@Test
	void testValidMeasurementName() {
		test.setIngredientMeasurementString("QUANTITY");

		assertThrows(IllegalArgumentException.class, () -> test.updateIngredientMeasurementType());
	}

	@Test
	void testInvalidMeasurement() {
		test.setIngredientMeasurementString("invalid");

		assertThrows(IllegalArgumentException.class, () -> test.updateIngredientMeasurementType());
	}

}
