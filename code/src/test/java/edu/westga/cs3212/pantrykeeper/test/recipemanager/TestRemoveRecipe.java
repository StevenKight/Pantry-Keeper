package edu.westga.cs3212.pantrykeeper.test.recipemanager;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.LoginManager;
import edu.westga.cs3212.pantrykeeper.model.Recipe;
import edu.westga.cs3212.pantrykeeper.model.RecipeManager;

class TestRemoveRecipe {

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
	}

	@Test
	void testNullRecipe() {
		RecipeManager testRecipeBook = new RecipeManager();
		
		assertThrows(IllegalArgumentException.class, () -> {
			testRecipeBook.removeRecipe(null);
		});
	}
	
	@Test
	void testNonExistantRecipe() {
		RecipeManager testRecipeBook = new RecipeManager();
		Recipe recipeOne = new Recipe("Test Recipe One", "Test Recipe Description", "0", "30");
		
		assertFalse(testRecipeBook.removeRecipe(recipeOne));
	}
	
	@Test
	void testAddOneRecipe() {
		RecipeManager testRecipeBook = new RecipeManager();
		Recipe recipeOne = new Recipe("Test Recipe One", "Test Recipe Description", "0", "30");
		
		testRecipeBook.addRecipe(recipeOne);
		
		assertEquals(1, testRecipeBook.getRecipes().size());
		assertTrue(testRecipeBook.removeRecipe(recipeOne));
		assertEquals(0, testRecipeBook.getRecipes().size());
	}
	
	@Test
	void testAddTwoRecipe() {
		RecipeManager testRecipeBook = new RecipeManager();
		Recipe recipeOne = new Recipe("Test Recipe One", "Test Recipe Description", "0", "30");
		Recipe recipeTwo = new Recipe("Test Recipe Two", "Test Recipe Description", "0", "30");
		
		testRecipeBook.addRecipe(recipeOne);
		testRecipeBook.addRecipe(recipeTwo);
		
		assertEquals(2, testRecipeBook.getRecipes().size());
		assertTrue(testRecipeBook.removeRecipe(recipeOne));
		assertTrue(testRecipeBook.removeRecipe(recipeTwo));
		assertEquals(0, testRecipeBook.getRecipes().size());
	}
	
	@Test
	void testAddFoutRecipe() {
		RecipeManager testRecipeBook = new RecipeManager();
		Recipe recipeOne = new Recipe("Test Recipe One", "Test Recipe Description", "0", "30");
		Recipe recipeTwo = new Recipe("Test Recipe Two", "Test Recipe Description", "0", "30");
		Recipe recipeThree = new Recipe("Test Recipe Three", "Test Recipe Description", "0", "30");
		Recipe recipeFour = new Recipe("Test Recipe Four", "Test Recipe Description", "0", "30");
		
		testRecipeBook.addRecipe(recipeOne);
		testRecipeBook.addRecipe(recipeTwo);
		testRecipeBook.addRecipe(recipeThree);
		testRecipeBook.addRecipe(recipeFour);
		
		assertEquals(4, testRecipeBook.getRecipes().size());
		assertTrue(testRecipeBook.removeRecipe(recipeOne));
		assertTrue(testRecipeBook.removeRecipe(recipeTwo));
		assertTrue(testRecipeBook.removeRecipe(recipeThree));
		assertTrue(testRecipeBook.removeRecipe(recipeFour));
		assertEquals(0, testRecipeBook.getRecipes().size());
	}

}
