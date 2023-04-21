package edu.westga.cs3212.pantrykeeper.test.recipe;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.Recipe;

class TestAddStep {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.enableTesting();
	}

	@Test
	void testNullStepString() {
		Recipe testRecipe = new Recipe("Name", "Description", null, null);
		assertThrows(IllegalArgumentException.class, () -> {
			testRecipe.addStep(null);
		});
	}

	@Test
	void testBlankStepString() {
		Recipe testRecipe = new Recipe("Name", "Description", null, null);
		testRecipe.addStep("");
		
		String steps = "";
		for (String currStep : testRecipe.getRecipeStepsList()) {
			steps += currStep;
		}

		assertEquals("", steps);
	}

	@Test
	void testEmptyStepString() {
		Recipe testRecipe = new Recipe("Name", "Description", null, null);
		testRecipe.addStep(" ");
		
		String steps = "";
		for (String currStep : testRecipe.getRecipeStepsList()) {
			steps += currStep;
		}

		assertEquals("", steps);
	}

	@Test
	void testValidStepString() {
		Recipe testRecipe = new Recipe("Name", "Description", null, null);
		testRecipe.addStep("New step");

		String steps = "";
		for (String currStep : testRecipe.getRecipeStepsList()) {
			steps += currStep;
		}

		assertEquals("New step", steps);
	}
}