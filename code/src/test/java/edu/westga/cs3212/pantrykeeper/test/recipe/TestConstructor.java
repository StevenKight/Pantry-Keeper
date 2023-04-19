package edu.westga.cs3212.pantrykeeper.test.recipe;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.Recipe;

class TestConstructor {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.setCommunicationServer();
		ConnectionManager.enableTesting();
	}

	@Test
	void testValidContsructor() {
		Recipe recipe = new Recipe("Name", "desc", "1", "10");
		assertAll(() -> assertEquals("Name", recipe.getRecipeName()),
				() -> assertEquals("desc", recipe.getRecipeDescription()),
				() -> assertEquals("1:10", recipe.getRecipeTotalTime()),
				() -> assertEquals(0, recipe.getRecipeStepsList().size()),
				() -> assertEquals(0, recipe.getIngredients().getIngredients().size()));
	}

	@Test
	void testNullRecipeName() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Recipe(null, "desc", "1", "00");
		});
	}

	@Test
	void testEmptyName() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Recipe("", "desc", "1", "00");
		});
	}

	@Test
	void testBlankName() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Recipe(" ", "desc", "1", "00");
		});
	}

	@Test
	void testNullDescription() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Recipe("Name", null, "1", "00");
		});
	}
}
