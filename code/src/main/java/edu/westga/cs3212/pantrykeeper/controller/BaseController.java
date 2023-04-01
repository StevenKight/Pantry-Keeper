package edu.westga.cs3212.pantrykeeper.controller;

import java.io.IOException;

import edu.westga.cs3212.pantrykeeper.model.Utilities;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Control;
import javafx.stage.Stage;

/**
 * Controller to change scenes
 * 
 * @author Team 3
 * @version Spring 2023
 *
 */
public class BaseController {

	/**
	 * Changes the view to the next given FXML view.
	 * 
	 * @param control The control to get the stage of the view.
	 * @param fxml    The file path to the next view
	 * @throws IOException
	 */
	public void changeScene(Control control, String fxml) throws IOException {
		FXMLLoader loader = new FXMLLoader(getClass().getResource("../" + fxml));
		Parent root = loader.load();
		Scene scene = new Scene(root);

		Stage stage = (Stage) control.getScene().getWindow();
		
		if (fxml.equals(Utilities.AppConstants.MAIN_GUI_FXML)) {
			MainPageController controller = loader.getController();
			controller.initializeEventHandlers(stage);
		}
		
		stage.setScene(scene);

		stage.show();
	}

	/**
	 * Sets the given control to have a red outline.
	 * 
	 * @param control The control object to alter.
	 */
	public void alertError(Control control) {
		control.setStyle("-fx-border-color: red ; -fx-border-width: 1px ;");
	}
}
