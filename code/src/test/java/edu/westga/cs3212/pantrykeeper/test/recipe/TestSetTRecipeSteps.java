package edu.westga.cs3212.pantrykeeper.test.recipe;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.Recipe;

class TestSetTRecipeSteps {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.setCommunicationServer();
		ConnectionManager.enableTesting();
	}

	@Test
	void testValidRecipeSteps() {
		Recipe recipe = new Recipe("Name", "desc", "1", "00");
		ArrayList<String> steps = new ArrayList<String>();
		steps.add("NewStep");
		recipe.setRecipeSteps(steps);
		assertEquals(1, recipe.getRecipeSteps().size());
	}

	@Test
	void testNullRecipeSteps() {
		Recipe recipe = new Recipe("Name", "desc", "1", "00");
		assertThrows(IllegalArgumentException.class, () -> {
			recipe.setRecipeSteps(null);
		});
	}

}
