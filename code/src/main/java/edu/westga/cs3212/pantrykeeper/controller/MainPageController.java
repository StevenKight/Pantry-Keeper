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
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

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
		this.usersShopping = new IngredientManager(LoginManager.getUsername() + "_Shopping");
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
		for (int index = 0; index < numberRows; index++) {
			HBox row = new HBox(Utilities.AppConstants.RECIPE_SPACING);
			row.setMinSize(vboxWidth, Utilities.AppConstants.RECIPE_ROW_HEIGHT);
			row.setMaxSize(vboxWidth, Utilities.AppConstants.RECIPE_ROW_HEIGHT);
			row.setPrefSize(vboxWidth, Utilities.AppConstants.RECIPE_ROW_HEIGHT);

			for (int jIndex = 0; jIndex < Utilities.AppConstants.RECIPES_PER_ROW; jIndex++) {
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

		String recipeName = this.recipeNameDialog();

		Recipe newRecipe = new Recipe(recipeName, "", "0", "0");

		if (this.usersRecipeBook.findRecipe(newRecipe.getRecipeName()) == null) {
			newRecipe = this.displayNewRecipe(newRecipe);
			this.usersRecipeBook.addRecipe(newRecipe);

			this.loadDisplay();
		} else {
			Alert error = new Alert(AlertType.ERROR);
			error.setContentText("Recipe already exists");
			error.show();
		}
	}

	private Recipe displayNewRecipe(Recipe newRecipe) throws IOException {
		Stage mainStage = (Stage) this.welcomeUserLabel.getScene().getWindow();

		FXMLLoader loader = new FXMLLoader(getClass().getResource("../" + Utilities.AppConstants.VIEW_RECIPE_FXML));
		RecipeViewController controller = new RecipeViewController(newRecipe);
		loader.setController(controller);
		Node root = loader.load();
		controller.enableEditing();

		Stage dialog = new Stage();
		dialog.setScene(new Scene((Parent) root));
		dialog.setTitle("New recipe.");
		dialog.initModality(Modality.WINDOW_MODAL);
		dialog.initOwner(mainStage);

		dialog.showAndWait();

		return controller.getRecipeData();
	}

	@FXML
	void removeRecipeClicked(ActionEvent event) throws IOException {

		String recipeName = this.recipeNameDialog();

		Recipe removeRecipe = new Recipe(recipeName, "", "0", "0");

		if (!this.usersRecipeBook.removeRecipe(removeRecipe)) {
			Alert error = new Alert(AlertType.ERROR);
			error.setContentText("Recipe does not exists");
			error.show();
		}

		this.loadDisplay();
	}

	private String recipeNameDialog() {
		TextInputDialog inputDialog = new TextInputDialog();
		inputDialog.setContentText("Recipe Name: ");
		inputDialog.setHeaderText("Please enter the recipe name.");
		inputDialog.showAndWait();

		String recipeName = "";
		String result = inputDialog.getResult();
		if (inputDialog.getResult() != null) {
			recipeName = result;
		}
		return recipeName;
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
