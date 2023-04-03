package edu.westga.cs3212.pantrykeeper.test.recipemanager;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.LoginManager;
import edu.westga.cs3212.pantrykeeper.model.Recipe;
import edu.westga.cs3212.pantrykeeper.model.RecipeManager;

class TestConstructor {

	private static final int numberOfRecipes = 3;

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.setCommunicationServer();
		ConnectionManager.enableTesting();

		for (int i = 0; i < numberOfRecipes; i++) {
			String insertRecipe = "INSERT INTO Recipes(recipename, username, recipeDescription, recipeTotalTime, recipeSteps) VALUES (\"Test Recipe %s\", \"t\", \"Test Recipe Description\", \"10:00\", \"Test Recipe Steps\");";
			ConnectionManager.alterDataSQL(String.format(insertRecipe, i));
		}
	}

	@AfterAll
	static void tearDown() throws Exception {
		ConnectionManager.alterDataSQL("DELETE FROM Recipes WHERE username=\"t\";");
	}

	@Test
	void testLoadingUser() {
		LoginManager.authorizeUser("t", "t");

		RecipeManager test = new RecipeManager();
		assertEquals(numberOfRecipes, test.getRecipes().size());

		int count = 0;
		for (Recipe current : test.getRecipes()) {
			assertEquals(current.getRecipeName(), String.format("Test Recipe %s", count++));
		}
	}

}
