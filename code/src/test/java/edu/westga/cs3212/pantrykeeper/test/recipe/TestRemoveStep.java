package edu.westga.cs3212.pantrykeeper.test.recipe;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.Recipe;

class TestRemoveStep {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.enableTesting();
	}

	@Test
	void testNullStepString() {
		Recipe testRecipe = new Recipe("Name", "Description", null, null);
		assertThrows(IllegalArgumentException.class, () -> {
			testRecipe.removeStep(null);
		});
	}

	@Test
	void testBlankStepString() {
		Recipe testRecipe = new Recipe("Name", "Description", null, null);
		assertThrows(IllegalArgumentException.class, () -> {
			testRecipe.removeStep("");
		});
	}

	@Test
	void testEmptyStepString() {
		Recipe testRecipe = new Recipe("Name", "Description", null, null);
		assertThrows(IllegalArgumentException.class, () -> {
			testRecipe.removeStep(" ");
		});
	}

	@Test
	void testValidStepString() {
		Recipe testRecipe = new Recipe("Name", "Description", null, null);
		String step = "New step";
		testRecipe.addStep(step);

		testRecipe.removeStep(step);

		String steps = "";
		for (String currStep : testRecipe.getRecipeStepsList()) {
			steps += currStep;
		}

		assertEquals("", steps);
	}

}
