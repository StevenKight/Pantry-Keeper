package edu.westga.cs33212.pantrykeeper.test.ingredient;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.Measurement;

class TestConstructor {

	@Test
	void testCreateValidIngredient() {
		Ingredient newIngredient = new Ingredient("Oil", 2, Measurement.OUNCE);
		
		assertAll(
				() -> assertEquals("Oil", newIngredient.getName()),
				() -> assertEquals(2, newIngredient.getQuantity()),
				() -> assertEquals(Measurement.OUNCE, newIngredient.getIngredientMeasurementType())
				);
	}
	
	@Test
	void testNullIngredientName() {
		assertThrows(NullPointerException.class, () -> {
			new Ingredient(null, 2, Measurement.GRAM);
		});
	}
	
	@Test
	void testEmptyName() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Ingredient("",2, Measurement.QUANTITY);
		});
	}
	
	@Test
	void testBlankName() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Ingredient(" ", 2, Measurement.GRAM);
		});
	}
	
	@Test
	void testQuantityBelowZero() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Ingredient("Oil", -1, Measurement.GRAM);
		});
	}
	
	@Test
	void testQuantityAtZero() {
		Ingredient newIngredient = new Ingredient("Oil", 0, Measurement.OUNCE);
		
		assertEquals(0, newIngredient.getQuantity());
	}
	
	@Test
	void testNullIngredientMeasurementType() {
		assertThrows(NullPointerException.class, () -> {
			new Ingredient("Oil", 2, null);
		});
	}
}
