package edu.westga.cs3212.pantrykeeper.test.recipe;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.Recipe;

class TestSetName {

	@Test
	void testSetValidName() {
		Recipe recipe = new Recipe("Name", "Desc", "1", "00", true);
		recipe.setRecipeName("NewName");
		assertEquals("NewName", recipe.getRecipeName());
	}
	
	@Test
	void testSetNullName() {
		Recipe recipe = new Recipe("Name", "Desc", "1", "00", true);
		assertThrows(IllegalArgumentException.class, ()->{
			recipe.setRecipeName(null);
		});
	}
	
	@Test
	void testSetEmptyName() {
		Recipe recipe = new Recipe("Name", "Desc", "1", "00", true);
		assertThrows(IllegalArgumentException.class, ()->{
			recipe.setRecipeName("");
		});
	}
	
	@Test
	void testSetBlankName() {
		Recipe recipe = new Recipe("Name", "Desc", "1", "00", true);
		assertThrows(IllegalArgumentException.class, ()->{
			recipe.setRecipeName(" ");
		});
	}
}
