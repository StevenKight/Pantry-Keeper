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
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuItem;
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
public class MainPageController extends BaseController implements EventHandler<ActionEvent> {

	private IngredientManager usersPantry;
	private IngredientManager usersShopping;
	private RecipeManager usersRecipeBook;

	@FXML
	private Button logoutButton;

	@FXML
	private Button removeIngredient;

	@FXML
	private Button editIngredient;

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
	private Tab shoppingListTab;

	@FXML
	private ListView<Ingredient> ingredientsListView;

	@FXML
	private ListView<Ingredient> shoppingListView;

	@FXML
	private MenuItem allRecipesMenuItem;

	@FXML
	private MenuItem allIngredientsMenuItem;

	@FXML
	private MenuItem someIngredientsMenuItem;

	@FXML
	private MenuItem noIngredientsMenuItem;

	/**
	 * Initialize event handlers.
	 *
	 * @param stage the stage
	 */
	public void initializeEventHandlers(Stage stage) {
		stage.addEventHandler(ActionEvent.ACTION, this);
	}

	/**
	 * Initializes the controller
	 * 
	 * @throws SQLException
	 */
	public void initialize() throws SQLException {
		String welcomeText = "Welcome " + LoginManager.getUsername();
		this.welcomeUserLabel.setText(welcomeText);

		this.loadDisplay();

		this.setupButtonBindings();
	}

	private void loadDisplay() {
		this.clearDisplay();

		this.loadPantry();
		this.displayPantryIngredients();
		this.displayShoppingItems();

		this.loadRecipes();
		this.displayRecipes(this.createRecipeControls());
	}

	private void loadPantry() {
		this.usersPantry = new IngredientManager(LoginManager.getUsername());
		this.usersShopping = new IngredientManager(Utilities.AppConstants.SHOPPING_USERNAME);
	}

	private void displayPantryIngredients() {
		ArrayList<Ingredient> userIngredients = this.usersPantry.getIngredients();
		ObservableList<Ingredient> items = FXCollections.observableArrayList(userIngredients);
		this.ingredientsListView.setItems(items);
	}

	private void displayShoppingItems() {
		ArrayList<Ingredient> userShopping = this.usersShopping.getIngredients();
		ObservableList<Ingredient> items = FXCollections.observableArrayList(userShopping);
		this.shoppingListView.setItems(items);
	}

	private void loadRecipes() {
		this.usersRecipeBook = new RecipeManager();
		this.usersRecipeBook.loadMakability(this.usersPantry);
	}

	private void displayRecipes(ArrayList<RecipeControl> recipes) {
		double vboxWidth = this.recipeDisplayBox.getWidth();

		int numberRows = (int) Math.ceil(recipes.size() / Utilities.AppConstants.RECIPES_PER_ROW);

		int recipeIndex = 0;
		for (int i = 0; i < numberRows; i++) {
			HBox row = new HBox(Utilities.AppConstants.RECIPE_SPACING);
			row.setMinSize(vboxWidth, Utilities.AppConstants.RECIPE_ROW_HEIGHT);
			row.setMaxSize(vboxWidth, Utilities.AppConstants.RECIPE_ROW_HEIGHT);
			row.setPrefSize(vboxWidth, Utilities.AppConstants.RECIPE_ROW_HEIGHT);

			for (int j = 0; j < Utilities.AppConstants.RECIPES_PER_ROW; j++) {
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
		for (Recipe current : this.usersRecipeBook.getRecipes()) {
			recipes.add(new RecipeControl(current));
		}
		return recipes;
	}

	private void clearDisplay() {
		this.recipeDisplayBox.getChildren().clear();
		this.ingredientsListView.getItems().clear();
		this.shoppingListView.getItems().clear();
	}

	private void setupButtonBindings() {
		this.removeIngredient.disableProperty()
				.bind(Bindings.isNull(this.ingredientsListView.getSelectionModel().selectedItemProperty()));
		this.editIngredient.disableProperty()
				.bind(Bindings.isNull(this.ingredientsListView.getSelectionModel().selectedItemProperty()));
		this.removeShoppingItem.disableProperty()
				.bind(Bindings.isNull(this.shoppingListView.getSelectionModel().selectedItemProperty()));

		this.removeRecipe.setDisable(true);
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
		System.out.println("Not yet Implemented");
	}

	@FXML
	void removeRecipeClicked(ActionEvent event) throws IOException {
		System.out.println("Not yet Implemented");
	}

	@FXML
	void addIngredientClicked(ActionEvent event) throws IOException {
		this.displayIngredientDialog(this.usersPantry, null);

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
	void editIngredientClicked(ActionEvent event) throws IOException, SQLException {
		Ingredient selected = this.ingredientsListView.getSelectionModel().getSelectedItem();
		this.usersPantry.removeIngredient(selected);

		this.displayIngredientDialog(this.usersPantry, selected);

		this.loadDisplay();
	}

	private void displayIngredientDialog(IngredientManager list, Ingredient current) throws IOException {
		Stage mainStage = (Stage) this.welcomeUserLabel.getScene().getWindow();

		FXMLLoader loader = new FXMLLoader(getClass().getResource("../" + Utilities.AppConstants.ADD_GUI_FXML));

		AddPageController controller = null;
		if (current == null) {
			controller = new AddPageController();
		} else {
			controller = new AddPageController(current);
		}

		loader.setController(controller);
		Node root = loader.load();

		Stage dialog = new Stage();
		dialog.setScene(new Scene((Parent) root));
		dialog.setTitle("Ingredient Page");
		dialog.initModality(Modality.WINDOW_MODAL);
		dialog.initOwner(mainStage);
		dialog.showAndWait();

		Ingredient newIngredient = controller.getNewIngredient();

		if (newIngredient != null) {
			list.addIngredient(newIngredient);
		}
	}

	@FXML
	void addShoppingItemClicked(ActionEvent event) throws IOException {
		this.displayIngredientDialog(this.usersShopping, null);

		this.loadDisplay();
	}

	@FXML
	void removeShoppingItemClicked(ActionEvent event) throws IOException, SQLException {
		Ingredient selected = this.shoppingListView.getSelectionModel().getSelectedItem();

		if (selected == null) {
			throw new NullPointerException("No shopping item selected");
		}

		this.usersShopping.removeIngredient(selected);
		this.loadDisplay();
	}

	@FXML
	void sortByAllRecipesngredients() {
		this.recipeDisplayBox.getChildren().clear();
		this.displayRecipes(this.createRecipeControls());
	}

	@FXML
	void sortByHasAllIngredients() {
		ArrayList<RecipeControl> sortedRecipes = new ArrayList<RecipeControl>();
		for (Recipe currRecipe : this.usersRecipeBook.getRecipes()) {
			if (currRecipe.getIsMakable() == 1) {
				sortedRecipes.add(new RecipeControl(currRecipe));
			}
		}
		this.recipeDisplayBox.getChildren().clear();
		this.displayRecipes(sortedRecipes);
	}

	@FXML
	void sortByHasSomeIngredients() {
		ArrayList<RecipeControl> sortedRecipes = new ArrayList<RecipeControl>();
		for (Recipe currRecipe : this.usersRecipeBook.getRecipes()) {
			if (currRecipe.getIsMakable() == 0) {
				sortedRecipes.add(new RecipeControl(currRecipe));
			}
		}
		this.recipeDisplayBox.getChildren().clear();
		this.displayRecipes(sortedRecipes);
	}

	@FXML
	void sortByHasNoIngredients() {
		ArrayList<RecipeControl> sortedRecipes = new ArrayList<RecipeControl>();
		for (Recipe currRecipe : this.usersRecipeBook.getRecipes()) {
			if (currRecipe.getIsMakable() == -1) {
				sortedRecipes.add(new RecipeControl(currRecipe));
			}
		}

		this.recipeDisplayBox.getChildren().clear();
		this.displayRecipes(sortedRecipes);
	}
	
	@FXML
	void shoppingListTabClicked(ActionEvent event) {
		this.loadDisplay();
	}

	/**
	 * Handle.
	 *
	 * @param event the event
	 */
	@Override
	public void handle(ActionEvent event) {
		if (event.getSource() == event.getTarget()) {
			this.loadDisplay();
			event.consume();
		}
	}

}
