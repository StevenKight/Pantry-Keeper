package edu.westga.cs3212.pantrykeeper.controller;

import java.sql.SQLException;

import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.Recipe;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.layout.AnchorPane;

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
	private Button addStepButton;

	@FXML
	private Button removeStepButton;

	@FXML
	private AnchorPane stageBackground;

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
		this.recipeNameLabel.setText(this.recipeData.getRecipeName());
		this.timeLabel.setText(this.recipeData.getRecipeTotalTime());
		this.descriptionTextArea.setText(this.recipeData.getRecipeDescription());

		this.stepsListView.setItems(FXCollections.observableArrayList(this.recipeData.getRecipeSteps()));
		this.ingredientsListView
				.setItems(FXCollections.observableArrayList(this.recipeData.getIngredients().getIngredients()));
	}
}
