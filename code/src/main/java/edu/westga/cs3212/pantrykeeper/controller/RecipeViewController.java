package edu.westga.cs3212.pantrykeeper.controller;

import java.io.IOException;
import java.sql.SQLException;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.IngredientManager;
import edu.westga.cs3212.pantrykeeper.model.LoginManager;
import edu.westga.cs3212.pantrykeeper.model.Recipe;
import edu.westga.cs3212.pantrykeeper.model.Utilities;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Defines the view controller for the recipe dialog.
 * 
 * @author Garrett Brenner
 *
 * @version Spring 2023
 *
 */
public class RecipeViewController extends BaseController {

	@FXML
	private Label recipeNameLabel;

	@FXML
	private TextArea timeTextArea;

	@FXML
	private TextArea descriptionTextArea;

	@FXML
	private ListView<String> stepsListView;

	@FXML
	private ListView<Ingredient> ingredientsListView;

	@FXML
	private Button addIngredientButton;

	@FXML
	private Button removeIngredientButton;

	@FXML
	private Button editIngredientButton;

	@FXML
	private Button addStepButton;

	@FXML
	private Button removeStepButton;

	@FXML
	private AnchorPane stageBackground;

	@FXML
	private Button shareRecipeButton;

	@FXML
	private Button addToShoppingButton;

	private Recipe recipeData;

	/**
	 * Constructor to initialize the recipe.
	 * 
	 * @param recipe The recipe to load.
	 */
	public RecipeViewController(Recipe recipe) {
		this.recipeData = recipe;
	}

	/**
	 * Getter for the recipe data.
	 * 
	 * @return the recipe data
	 */
	public Recipe getRecipeData() {
		return this.recipeData;
	}

	/**
	 * Initializes the controller
	 * 
	 * @throws SQLException
	 */
	public void initialize() {
		this.loadDisplay();
		this.setupButtonBindings();
	}

	private void loadDisplay() {
		this.recipeNameLabel.setText(this.recipeData.getRecipeName());

		this.timeTextArea.setText(this.recipeData.getRecipeTotalTime());
		this.timeTextArea.setStyle("-fx-text-alignment: center;");

		this.descriptionTextArea.setText(this.recipeData.getRecipeDescription());

		this.stepsListView.getItems().clear();
		this.ingredientsListView.getItems().clear();

		this.ingredientsListView
				.setItems(FXCollections.observableArrayList(this.recipeData.getIngredients().getIngredients()));
		this.stepsListView.setItems(FXCollections.observableArrayList(this.recipeData.getRecipeStepsList()));
	}

	private void setupButtonBindings() {
		this.removeIngredientButton.disableProperty()
				.bind(Bindings.isNull(this.ingredientsListView.getSelectionModel().selectedItemProperty()));
		this.removeStepButton.disableProperty()
				.bind(Bindings.isNull(this.stepsListView.getSelectionModel().selectedItemProperty()));
		this.editIngredientButton.disableProperty()
				.bind(Bindings.isNull(this.ingredientsListView.getSelectionModel().selectedItemProperty()));

		this.descriptionTextArea.textProperty().addListener((obs, old, niu) -> {
			this.recipeData.setRecipeDescription(this.descriptionTextArea.getText());
		});

		this.timeTextArea.textProperty().addListener((obs, old, niu) -> {
			String value = this.timeTextArea.getText();
			if (value.matches("(\\d?\\d?\\d?\\d)([:])(\\d?\\d?\\d?\\d)")) {
				String[] split = value.split(":");
				this.recipeData.setRecipeTotalTime(split[0], split[1]);
			} else {
				this.alertError(this.timeTextArea);
			}
		});
	}

	/**
	 * Enables editing of the time and description text areas.
	 */
	public void enableEditing() {
		this.timeTextArea.setEditable(true);
		this.descriptionTextArea.setEditable(true);
	}

	@FXML
	void addIngredientToRecipeClicked(ActionEvent event) throws IOException {
		this.displayIngredientDialog(null);

		this.loadDisplay();
		this.updateMainPage();
	}

	private void displayIngredientDialog(Ingredient current) throws IOException {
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
		dialog.initOwner((Stage) this.stageBackground.getScene().getWindow());
		dialog.showAndWait();

		Ingredient newIngredient = controller.getNewIngredient();

		if (newIngredient != null) {
			this.recipeData.getIngredients().addIngredient(newIngredient);
		}
	}

	@FXML
	void editIngredientClicked(ActionEvent event) throws IOException, SQLException {
		Ingredient selected = this.ingredientsListView.getSelectionModel().getSelectedItem();
		this.recipeData.getIngredients().removeIngredient(selected);

		this.displayIngredientDialog(selected);

		this.loadDisplay();
	}

	@FXML
	void removeIngredientClicked(ActionEvent event) throws IOException, SQLException {
		Ingredient selected = this.ingredientsListView.getSelectionModel().getSelectedItem();

		if (selected == null) {
			throw new NullPointerException("No ingredient selected");
		}

		this.recipeData.getIngredients().removeIngredient(selected);

		this.loadDisplay();
		this.updateMainPage();
	}

	@FXML
	void addStepClicked(ActionEvent event) throws IOException, SQLException {
		String step = this.displayStepDialog();

		this.recipeData.addStep(step);

		this.loadDisplay();
		this.updateMainPage();
	}

	private String displayStepDialog() {
		TextInputDialog inputDialog = new TextInputDialog();
		inputDialog.setContentText("Step: ");
		inputDialog.setHeaderText("Please enter the step.");
		inputDialog.showAndWait();

		String result = inputDialog.getResult();
		if (inputDialog.getResult() != null) {
			return "- " + result;
		}

		return "";
	}

	@FXML
	void removeStepClicked(ActionEvent event) throws IOException {
		String step = this.stepsListView.getSelectionModel().getSelectedItem();

		if (step == null) {
			throw new IllegalArgumentException("Step not selected");
		}

		this.recipeData.removeStep(step);

		this.loadDisplay();
		this.updateMainPage();
	}

	@FXML
	void addIngredientsToShoppingClicked(ActionEvent event) {
		IngredientManager usersShoppingList = new IngredientManager(Utilities.AppConstants.SHOPPING_USERNAME);
		
		for (Ingredient ingredient : this.recipeData.getIngredients().getIngredients()) {
			if (usersShoppingList.doesIngredientExist(ingredient)) {
				this.updateShoppingIngredient(usersShoppingList, ingredient);
			} else {
				usersShoppingList.addIngredient(ingredient);
			}
		}
		
		this.updateMainPage();
	}

	private void updateShoppingIngredient(IngredientManager usersShoppingList, Ingredient ingredient) {
		Ingredient originalIngredient = null;
		for (Ingredient currIngredient : usersShoppingList.getIngredients()) {
			if (currIngredient.getName().equalsIgnoreCase(ingredient.getName())) {
				originalIngredient = currIngredient;
			}
		}

		Ingredient newIngredient = ingredient;
		newIngredient.setQuantity(ingredient.getQuantity() + originalIngredient.getQuantity());

		usersShoppingList.removeIngredient(originalIngredient);
		usersShoppingList.addIngredient(newIngredient);
	}

	@FXML
	void shareRecipeClicked(ActionEvent event) {

		String username = "invalid";
		while (username.equals("invalid")) {
			username = this.promptForUsername();
			
			if (username.isEmpty()) {
				break;
			}
			
			if (!LoginManager.containsUsername(username)) {
				username = "invalid";
				Alert error = new Alert(AlertType.ERROR);
				error.setContentText("Could not find user with that username.");
				error.showAndWait();
			}
		}
		
		ConnectionManager.addRecipeForUser(username, this.recipeData);

	}
	
	private String promptForUsername() {
		TextInputDialog inputDialog = new TextInputDialog();
		inputDialog.setContentText("Username: ");
		inputDialog.setHeaderText("Please enter the username to share with.");
		inputDialog.showAndWait();

		String username = "";
		String result = inputDialog.getResult();
		if (inputDialog.getResult() != null) {
			username = result;
		}
		return username;
	}

	private void updateMainPage() {
		Stage currentStage = (Stage) this.stageBackground.getScene().getWindow();
		Stage mainStage = (Stage) currentStage.getOwner();

		mainStage.fireEvent(new ActionEvent());
	}
}
