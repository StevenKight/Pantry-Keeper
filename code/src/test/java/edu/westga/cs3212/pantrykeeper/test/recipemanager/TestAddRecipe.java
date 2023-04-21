package edu.westga.cs3212.pantrykeeper.test.recipemanager;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.RecipeManager;
import edu.westga.cs3212.pantrykeeper.model.LoginManager;
import edu.westga.cs3212.pantrykeeper.model.Recipe;
import edu.westga.cs3212.pantrykeeper.model.Utilities;

class TestAddRecipe {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.setCommunicationServer();
		ConnectionManager.enableTesting();
	}

	@BeforeEach
	void setUpBeforeEach() throws Exception {
		LoginManager.authorizeUser("t", "t");
	}

	@AfterEach
	void tearDown() throws Exception {
		LoginManager.loggout();
		ConnectionManager.alterDataSQL(Utilities.SQLConstants.DELETE_TEST_RECIPES);
	}

	@Test
	void testNullRecipe() {
		RecipeManager testRecipeBook = new RecipeManager();
		
		assertThrows(IllegalArgumentException.class, () -> {
			testRecipeBook.addRecipe(null);
		});
	}
	
	@Test
	void testAddOneRecipe() {
		RecipeManager testRecipeBook = new RecipeManager();
		Recipe recipeOne = new Recipe("Test Recipe One", "Test Recipe Description", "0", "30");
		
		assertTrue(testRecipeBook.addRecipe(recipeOne));
		assertEquals(1, testRecipeBook.getRecipes().size());
		assertTrue(testRecipeBook.getRecipes().contains(recipeOne));
	}
	
	@Test
	void testAddTwoRecipe() {
		RecipeManager testRecipeBook = new RecipeManager();
		Recipe recipeOne = new Recipe("Test Recipe One", "Test Recipe Description", "0", "30");
		Recipe recipeTwo = new Recipe("Test Recipe Two", "Test Recipe Description", "0", "30");
		
		assertTrue(testRecipeBook.addRecipe(recipeOne));
		assertTrue(testRecipeBook.addRecipe(recipeTwo));
		assertEquals(2, testRecipeBook.getRecipes().size());
		assertTrue(testRecipeBook.getRecipes().contains(recipeOne));
		assertTrue(testRecipeBook.getRecipes().contains(recipeTwo));
	}
	
	@Test
	void testAddFoutRecipe() {
		RecipeManager testRecipeBook = new RecipeManager();
		Recipe recipeOne = new Recipe("Test Recipe One", "Test Recipe Description", "0", "30");
		Recipe recipeTwo = new Recipe("Test Recipe Two", "Test Recipe Description", "0", "30");
		Recipe recipeThree = new Recipe("Test Recipe Three", "Test Recipe Description", "0", "30");
		Recipe recipeFour = new Recipe("Test Recipe Four", "Test Recipe Description", "0", "30");
		
		assertTrue(testRecipeBook.addRecipe(recipeOne));
		assertTrue(testRecipeBook.addRecipe(recipeTwo));
		assertTrue(testRecipeBook.addRecipe(recipeThree));
		assertTrue(testRecipeBook.addRecipe(recipeFour));
		assertEquals(4, testRecipeBook.getRecipes().size());
		assertTrue(testRecipeBook.getRecipes().contains(recipeOne));
		assertTrue(testRecipeBook.getRecipes().contains(recipeTwo));
		assertTrue(testRecipeBook.getRecipes().contains(recipeThree));
		assertTrue(testRecipeBook.getRecipes().contains(recipeFour));
	}

}
