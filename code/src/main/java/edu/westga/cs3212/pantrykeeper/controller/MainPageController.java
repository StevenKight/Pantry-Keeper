package edu.westga.cs3212.pantrykeeper.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;

/**
 * The controller to handle the main application page
 * 
 * @author Garrett Brenner
 * @version Spring 2023
 *
 */
public class MainPageController {

	@FXML
	private Button logoutButton;

	@FXML
	private Label welcomeUserLabel;

	@FXML
	private Tab recipesTab;

	@FXML
	private Tab ingredientsTab;

	@FXML
	private ListView<?> ingredientsListView;

	@FXML
	private Tab shoppingListTab;

}
