package edu.westga.cs3212.pantrykeeper.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

import edu.westga.cs3212.pantrykeeper.model.Ingredient;
import edu.westga.cs3212.pantrykeeper.model.IngredientManager;
import edu.westga.cs3212.pantrykeeper.model.Measurement;
import edu.westga.cs3212.pantrykeeper.model.Utilities;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Controller for the add collectible page.
 * 
 * @author Steven Kight
 * @version Fall 2022
 */
public class AddPageController extends BaseController {

	private Ingredient newIngredient;
	
	private Ingredient existingIngredient;

	@FXML
	private Button submitButton;
	@FXML
	private TextField ingredientName;
	@FXML
	private TextField quantity;
	@FXML
	private ComboBox<String> measurements;
	
	public AddPageController(Ingredient toEdit) {
		this.existingIngredient = toEdit;
	}
	
	public AddPageController() {
		this(null);
	}

	/**
	 * @return the newIngredient
	 */
	public Ingredient getNewIngredient() {
		return this.newIngredient;
	}

	/**
	 * Initializes the view of the add page.
	 * 
	 * @throws SQLException
	 */
	public void initialize() {
		this.setupConditionComboBox();
		this.setupButtonEnabling();
		
		if (this.existingIngredient != null) {
			this.ingredientName.setText(this.existingIngredient.getName());
			this.quantity.setText(Integer.toString(this.existingIngredient.getQuantity()));
			this.measurements.getSelectionModel().select(this.existingIngredient.getIngredientMeasurementType().getAbbrev());
		}
	}

	@FXML
	private void addIngredient() throws IOException, SQLException {

		boolean validInputs = this.validateInput();

		if (validInputs) {
			String name = this.ingredientName.getText();
			int quantity = Integer.parseInt(this.quantity.getText());
			String abbrev = this.measurements.getValue();

			this.newIngredient = new Ingredient(name, quantity, Measurement.of(abbrev));

			Stage currentStage = (Stage) this.submitButton.getScene().getWindow();
			currentStage.setUserData(this.newIngredient);

			currentStage.close();
		}
	}

	@FXML
	private void cancelAdd() throws IOException {
		Stage currentStage = (Stage) this.submitButton.getScene().getWindow();
		currentStage.setUserData(this.newIngredient);

		currentStage.close();
	}

	private void setupConditionComboBox() {

		ArrayList<String> measurements = new ArrayList<String>();
		for (Measurement value : Measurement.values()) {
			measurements.add(value.getAbbrev());
		}

		this.measurements.setItems(FXCollections.observableArrayList(measurements));
	}

	private boolean validateInput() {
		boolean[] validInputs = new boolean[] { true, true, true };

		if (this.ingredientName.getText().isBlank()) {
			this.alertError(this.ingredientName);
			validInputs[0] = false;
		}
		if (this.measurements.getValue() == null || this.measurements.getValue().isBlank()) {
			this.alertError(this.measurements);
			validInputs[1] = false;
		}
		if (this.quantity.getText().isBlank()) {
			this.alertError(this.quantity);
			validInputs[2] = false;
		}

		try {
			Integer.parseInt(this.quantity.getText());
		} catch (NumberFormatException nfe) {
			this.alertError(this.quantity);
			validInputs[2] = false;
		}

		return validInputs[0] && validInputs[1] && validInputs[2];
	}

	private void setupButtonEnabling() {
		this.submitButton.disableProperty()
				.bind(Bindings.isEmpty(this.measurements.idProperty()).or(this.measurements.valueProperty().isNull())
						.or((Bindings.isEmpty(this.quantity.textProperty()))
								.or(Bindings.isEmpty(this.ingredientName.textProperty()))));
	}
}
