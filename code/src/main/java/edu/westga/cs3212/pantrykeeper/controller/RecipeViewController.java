package edu.westga.cs3212.pantrykeeper.controller;

import edu.westga.cs3212.pantrykeeper.model.Recipe;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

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
	private ListView<String> ingredientsListView;

	@FXML
	private Button addIngredientButton;

	@FXML
	private Button removeIngredientButton;

	@FXML
	private Button addStepButton;

	@FXML
	private Button removeStepButton;

	public void initialize() {
		Stage currentStage = (Stage) this.recipeNameLabel.getScene().getWindow();
		Recipe userRecipe = (Recipe) currentStage.getUserData();
	}
}
