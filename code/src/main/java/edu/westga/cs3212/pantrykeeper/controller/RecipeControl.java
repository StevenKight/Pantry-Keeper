/*
 * Copyright (c) 2011, 2014 Oracle and/or its affiliates.
 * All rights reserved. Use is subject to license terms.
 *
 * This file is available and licensed under the following license:
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 *
 *  - Redistributions of source code must retain the above copyright
 *    notice, this list of conditions and the following disclaimer.
 *  - Redistributions in binary form must reproduce the above copyright
 *    notice, this list of conditions and the following disclaimer in
 *    the documentation and/or other materials provided with the distribution.
 *  - Neither the name of Oracle nor the names of its
 *    contributors may be used to endorse or promote products derived
 *    from this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS
 * "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT
 * LIMITED TO, THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR
 * A PARTICULAR PURPOSE ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT
 * OWNER OR CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL,
 * SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT
 * LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE,
 * DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON ANY
 * THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package edu.westga.cs3212.pantrykeeper.controller;

import java.io.IOException;

import edu.westga.cs3212.pantrykeeper.model.Recipe;
import edu.westga.cs3212.pantrykeeper.model.Utilities;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Sample custom control hosting a text field and a button.
 * 
 * @author Steven Kight, Garrett Brenner
 * @version spring 2023
 */
public class RecipeControl extends VBox {

	@FXML
	private Label recipeName;

	@FXML
	private Label recipeTime;

	@FXML
	private Label recipeIngredientSize;
	
	@FXML
	private Pane color;
	
	private Recipe recipeData;

	/**
	 * Initializes a new control for a recipe.
	 * 
	 * @param name Name of the recipe.
	 * @param color Color of bottom box.
	 */
    public RecipeControl(Recipe recipe, String color) {
    	this.recipeData = recipe;
    	
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(Utilities.AppConstants.RECIPE_CONTROL_FXML));
        fxmlLoader.setRoot(this);
        fxmlLoader.setController(this);
        
        try {
            fxmlLoader.load();  
            
            this.recipeName.setText(recipe.getRecipeName());
            this.recipeTime.setText(recipe.getRecipeTotalTime());
            int recipeSize = recipe.getIngredients().getIngredients().size();
            String size = Integer.toString(recipeSize) + " ingredients";
            this.recipeIngredientSize.setText(size);
            
            this.color.setStyle(String.format("-fx-background-color: %s;", color));
            this.color.setOpacity(0.5);
            
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
    }
    
    @FXML
	private void recipeControlonClick() throws IOException {
    	FXMLLoader loader = new FXMLLoader(getClass().getResource("../" + Utilities.AppConstants.VIEW_RECIPE_FXML));
    	RecipeViewController controller = new RecipeViewController(this.recipeData);
    	loader.setController(controller);
    	Node root = loader.load();
    	
		Stage dialog = new Stage();
		dialog.setScene(new Scene((Parent) root));
		dialog.setTitle("Add Ingredient");
		dialog.initModality(Modality.WINDOW_MODAL);
		dialog.initOwner((Stage) this.recipeName.getScene().getWindow());
		dialog.showAndWait();
	}

}
