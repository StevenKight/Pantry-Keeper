package edu.westga.cs33212.pantrykeeper.test.ingredient;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.Measurement;

class TestSetName {

	@Test
	void testSetNullIngredientName() {
		Ingredient testIngredient = new Ingredient("Name", 10, Measurement.QUANTITY);
		assertThrows(NullPointerException.class, () -> {
			testIngredient.setName(null);
		});
	}

	@Test
	void testSetEmptyName() {
		Ingredient testIngredient = new Ingredient("Name", 10, Measurement.QUANTITY);
		assertThrows(IllegalArgumentException.class, () -> {
			testIngredient.setName("");
		});
	}

	@Test
	void testSetBlankName() {
		Ingredient testIngredient = new Ingredient("Name", 10, Measurement.QUANTITY);
		assertThrows(IllegalArgumentException.class, () -> {
			testIngredient.setName(" ");
		});
	}
	
	@Test
	void testSetName() {
		Ingredient testIngredient = new Ingredient("Name", 10, Measurement.QUANTITY);
		testIngredient.setName("New Name");
		assertEquals("New Name", testIngredient.getName());
	}

}
