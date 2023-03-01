package edu.westga.cs3212.pantrykeeper.test.ingredient;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.Measurement;

class TestToString {

	@Test
	void testSingularNoneQuantityMeasurement() {
		Ingredient newIngredient = new Ingredient("Oil", 1, Measurement.OUNCE);
		
		assertEquals("1oz. of Oil", newIngredient.toString());
	}
	
	@Test
	void testMultipleNoneQuantityMeasurement() {
		Ingredient newIngredient = new Ingredient("Oil", 12, Measurement.OUNCE);
		
		assertEquals("12oz. of Oil", newIngredient.toString());
	}
	
	@Test
	void testSingularQuantityMeasurement() {
		Ingredient newIngredient = new Ingredient("Bread", 1, Measurement.QUANTITY);
		
		assertEquals("1 Bread", newIngredient.toString());
	}
	
	@Test
	void testMultipleQuantityMeasurement() {
		Ingredient newIngredient = new Ingredient("Bread", 12, Measurement.QUANTITY);
		
		assertEquals("12 Bread's", newIngredient.toString());
	}

}
