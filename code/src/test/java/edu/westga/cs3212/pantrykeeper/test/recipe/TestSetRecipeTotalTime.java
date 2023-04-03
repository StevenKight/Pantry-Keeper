package edu.westga.cs3212.pantrykeeper.test.recipe;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.Recipe;

class TestSetRecipeTotalTime {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.setCommunicationServer();
		ConnectionManager.enableTesting();
	}

	@Test
	void testSetValidHoursAndMinutes() {
		Recipe recipe = new Recipe("Name", "Desc", "1", "00");
		recipe.setRecipeTotalTime("2", "20");
		assertEquals("2:20", recipe.getRecipeTotalTime());
	}

	@Test
	void testSetInvalidHoursAndValidMinutes() {
		Recipe recipe = new Recipe("Name", "Desc", "1", "00");
		recipe.setRecipeTotalTime(null, "20");
		assertEquals("00:20", recipe.getRecipeTotalTime());
	}

	@Test
	void testSetValidHoursAndInvalidMinutes() {
		Recipe recipe = new Recipe("Name", "Desc", "1", "00");
		recipe.setRecipeTotalTime("2", null);
		assertEquals("2:00", recipe.getRecipeTotalTime());
	}

	@Test
	void testSetInvalidHoursAndInvalidMinutes() {
		Recipe recipe = new Recipe("Name", "Desc", "1", "10");
		recipe.setRecipeTotalTime(null, null);
		assertEquals("00:00", recipe.getRecipeTotalTime());
	}
}
