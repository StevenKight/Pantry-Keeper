package edu.westga.cs3212.pantrykeeper.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.IngredientManager;
import edu.westga.cs3212.pantrykeeper.model.LoginManager;
import edu.westga.cs3212.pantrykeeper.model.Utilities;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * The controller to handle the main application page
 * 
 * @author Garrett Brenner
 * @version Spring 2023
 *
 */
public class MainPageController extends BaseController {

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
		
		IngredientManager.loadUser(LoginManager.getUsername());
		this.loadDisplay();
		
		this.setupButtonBindings();
		
		ArrayList<RecipeControl> recipes = new ArrayList<RecipeControl>();
		recipes.add(new RecipeControl("Cake", "blue"));
		recipes.add(new RecipeControl("Rolls", "red"));
		recipes.add(new RecipeControl("Mashed Potatoes", "green"));
		recipes.add(new RecipeControl("Cupcakes", "green"));
		recipes.add(new RecipeControl("Tacos", "blue"));
		
		this.displayRecipes(recipes);
	}

	private void displayRecipes(ArrayList<RecipeControl> recipes) {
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
	
	private void loadDisplay() {
		this.clearDisplay();
		
		this.loadIngredients();
	}

	private void loadIngredients() {
		ArrayList<Ingredient> userIngredients = IngredientManager.getIngredients();
		ObservableList<Ingredient> items = FXCollections.observableArrayList(userIngredients);
		this.ingredientsListView.setItems(items);
	}
	
	private void clearDisplay() {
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
		IngredientManager.clear();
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
		this.changeScene(this.welcomeUserLabel, Utilities.AppConstants.ADD_GUI_FXML);
	}
	
	@FXML
	void removeIngredientClicked(ActionEvent event) throws IOException, SQLException {
		Ingredient selected = this.ingredientsListView.getSelectionModel().getSelectedItem();
		
		if (selected == null) {
			throw new NullPointerException("No ingredient selected");
		}
		
		IngredientManager.removeIngredient(selected);
		IngredientManager.getIngredients().clear();
		this.loadIngredients();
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
