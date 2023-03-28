package edu.westga.cs3212.pantrykeeper.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.IngredientManager;
import edu.westga.cs3212.pantrykeeper.model.LoginManager;
import edu.westga.cs3212.pantrykeeper.model.Recipe;
import edu.westga.cs3212.pantrykeeper.model.RecipeManager;
import edu.westga.cs3212.pantrykeeper.model.Utilities;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * The controller to handle the main application page
 * 
 * @author Garrett Brenner
 * @version Spring 2023
 *
 */
public class MainPageController extends BaseController {
	
	private IngredientManager usersPantry;
	private RecipeManager usersRecipeBook;

	@FXML
	private Button logoutButton;
	
	@FXML
	private Button removeIngredient;
	
	@FXML
	private Button removeRecipe;
	
	@FXML
	private Button removeShoppingItem;

	@FXML
	private Label welcomeUserLabel;
	
	@FXML
	private VBox recipeDisplayBox;

	@FXML
	private Tab recipesTab;

	@FXML
	private Tab ingredientsTab;

	@FXML
	private ListView<Ingredient> ingredientsListView;
	
	@FXML
	private ListView<Ingredient> shoppingListView;
	
	/**
	 * Initializes the controller
	 * @throws SQLException 
	 */
	public void initialize() throws SQLException {
		String welcomeText = "Welcome " + LoginManager.getUsername();
		this.welcomeUserLabel.setText(welcomeText);
		
		this.usersPantry = new IngredientManager();
		
		this.loadDisplay();
		
		this.setupButtonBindings();
	}
	
	private void loadDisplay() {
		this.clearDisplay();
		
		this.displayPantryIngredients();
		
		this.loadRecipes();
		this.displayRecipes();
	}

	private void displayPantryIngredients() {
		ArrayList<Ingredient> userIngredients = this.usersPantry.getIngredients();
		ObservableList<Ingredient> items = FXCollections.observableArrayList(userIngredients);
		this.ingredientsListView.setItems(items);
	}
	
	private void loadRecipes() {
		this.usersRecipeBook = new RecipeManager();
	}
	
	private void displayRecipes() {
		ArrayList<RecipeControl> recipes = this.createRecipeControls();
		double vboxWidth = this.recipeDisplayBox.getWidth();
		
		int numberRows = (int)Math.ceil(recipes.size() / Utilities.AppConstants.RECIPES_PER_ROW);
		
		int recipeIndex = 0;
		for (int i = 0; i < numberRows; i++) {
			HBox row = new HBox(Utilities.AppConstants.RECIPE_SPACING);
			row.setMinSize(vboxWidth, Utilities.AppConstants.RECIPE_ROW_HEIGHT);
			row.setMaxSize(vboxWidth, Utilities.AppConstants.RECIPE_ROW_HEIGHT);
			row.setPrefSize(vboxWidth, Utilities.AppConstants.RECIPE_ROW_HEIGHT);
			
			for (int j = 0; j <  Utilities.AppConstants.RECIPES_PER_ROW; j++) {
				if (recipeIndex >= recipes.size()) {
					break;
				}
				
				row.getChildren().add(recipes.get(recipeIndex++));
			}
			
			this.recipeDisplayBox.getChildren().add(row);
		}
	}
	
	private ArrayList<RecipeControl> createRecipeControls() {
		ArrayList<RecipeControl> recipes = new ArrayList<RecipeControl>();
		for(Recipe current : this.usersRecipeBook.getRecipes()) {
			recipes.add(new RecipeControl(current, "red"));
		}
		return recipes;
	}
	
	private void clearDisplay() {
		this.recipeDisplayBox.getChildren().clear();
		this.ingredientsListView.getItems().clear();
		this.shoppingListView.getItems().clear();
	}

	private void setupButtonBindings() {
		this.removeIngredient.disableProperty().bind(
					Bindings.isNull(this.ingredientsListView.getSelectionModel().selectedItemProperty()));
		this.removeShoppingItem.disableProperty().bind(
				Bindings.isNull(this.shoppingListView.getSelectionModel().selectedItemProperty()));
	}
	
	@FXML
	void logUserOut(ActionEvent event) throws IOException {
		this.clearDisplay();
		this.usersPantry = null;
		LoginManager.loggout();
		
		this.changeScene(this.welcomeUserLabel, Utilities.AppConstants.LOGIN_FXML);
	}
	
	@FXML
	void addRecipeClicked(ActionEvent event) throws IOException {
		System.out.print("Not yet Implemented");
	}
	
	@FXML
	void removeRecipeClicked(ActionEvent event) throws IOException {
		System.out.print("Not yet Implemented");
	}
	
	@FXML
	void addIngredientClicked(ActionEvent event) throws IOException {
		Stage dialog = new Stage();
	    Parent root = FXMLLoader.load(
	        AddPageController.class.getResource("../" + Utilities.AppConstants.ADD_GUI_FXML));
	    dialog.setScene(new Scene(root));
	    dialog.setTitle("Add Ingredient");
	    dialog.initModality(Modality.WINDOW_MODAL);
	    dialog.initOwner((Stage) this.welcomeUserLabel.getScene().getWindow());
	    dialog.showAndWait();
	    
	    Ingredient newIngredient = (Ingredient)dialog.getUserData();
	    this.usersPantry.addIngredient(newIngredient);
	    
	    this.loadDisplay();
	}
	
	@FXML
	void removeIngredientClicked(ActionEvent event) throws IOException, SQLException {
		Ingredient selected = this.ingredientsListView.getSelectionModel().getSelectedItem();
		
		if (selected == null) {
			throw new NullPointerException("No ingredient selected");
		}
		
		this.usersPantry.removeIngredient(selected);
		this.loadDisplay();
	}
	
	@FXML
	void addShoppingItemClicked(ActionEvent event) throws IOException {
		System.out.print("Not yet Implemented");
	}
	
	@FXML
	void removeShoppingItemClicked(ActionEvent event) throws IOException {
		System.out.print("Not yet Implemented");
	}

}
