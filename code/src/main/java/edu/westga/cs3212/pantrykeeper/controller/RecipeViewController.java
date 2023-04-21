package edu.westga.cs3212.pantrykeeper.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.Ingredient;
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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextInputDialog;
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
	private Label timeLabel;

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
		this.timeLabel.setText(this.recipeData.getRecipeTotalTime());
		this.descriptionTextArea.setText(this.recipeData.getRecipeDescription());

		this.stepsListView.getItems().clear();
		this.ingredientsListView.getItems().clear();

		this.ingredientsListView
				.setItems(FXCollections.observableArrayList(this.recipeData.getIngredients().getIngredients()));
		this.stepsListView.setItems(FXCollections.observableArrayList(this.recipeData.getRecipeSteps()));
	}

	private void setupButtonBindings() {
		this.removeIngredientButton.disableProperty()
				.bind(Bindings.isNull(this.ingredientsListView.getSelectionModel().selectedItemProperty()));
		this.removeStepButton.disableProperty()
				.bind(Bindings.isNull(this.stepsListView.getSelectionModel().selectedItemProperty()));
		this.editIngredientButton.disableProperty()
				.bind(Bindings.isNull(this.ingredientsListView.getSelectionModel().selectedItemProperty()));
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
	void removeStepClicked(ActionEvent event) throws IOException, SQLException {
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
		for (Ingredient ingredient : this.recipeData.getIngredients().getIngredients()) {
			if (ConnectionManager.doesIngredientExist(Utilities.AppConstants.SHOPPING_USERNAME, ingredient)) {
				this.updateShoppingIngredeint(ingredient);
			} else {
				ConnectionManager.addUserIngredient(Utilities.AppConstants.SHOPPING_USERNAME, ingredient);
			}
		}
	}

	private void updateShoppingIngredeint(Ingredient ingredient) {
		List<Ingredient> userIngredients = ConnectionManager
				.loadAllUserIngredients(Utilities.AppConstants.SHOPPING_USERNAME);
		Ingredient originalIngredient = null;

		for (Ingredient currIngredient : userIngredients) {
			if (currIngredient.getName().equalsIgnoreCase(ingredient.getName())) {
				originalIngredient = currIngredient;
			}
		}

		Ingredient newIngredient = ingredient;
		newIngredient.setQuantity(ingredient.getQuantity() + originalIngredient.getQuantity());

		ConnectionManager.removeUserIngredient(Utilities.AppConstants.SHOPPING_USERNAME, originalIngredient);
		ConnectionManager.addUserIngredient(Utilities.AppConstants.SHOPPING_USERNAME, newIngredient);
		
		this.updateMainPage();
	}

	@FXML
	void shareRecipeClicked(ActionEvent event) {
		System.out.println("Not implemented yet.");
	}

	private void updateMainPage() {
		Stage currentStage = (Stage) this.stageBackground.getScene().getWindow();
		Stage mainStage = (Stage) currentStage.getOwner();

		mainStage.fireEvent(new ActionEvent());
	}
}
