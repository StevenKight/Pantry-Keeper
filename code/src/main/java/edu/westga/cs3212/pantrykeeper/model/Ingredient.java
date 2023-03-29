package edu.westga.cs3212.pantrykeeper.model;

import com.google.gson.annotations.SerializedName;

/**
 * Class to define an ingredient object
 * 
 * @author Garrett Brenner
 * @version Spring 2023
 *
 */
public class Ingredient {

	@SerializedName("ingredientName")
	private String name;
	@SerializedName("quantity")
	private int quantity;

	private Measurement ingredientMeasurementType;

	@SerializedName("ingredientType")
	private String ingredientMeasurementString;

	/**
	 * Constructor to define a new ingredient object
	 * 
	 * @precondition name != null AND !name.isBlank() AND !name.isEmpty() AND
	 *               quantity >= 0 AND ingredientMeasurementType != null
	 * 
	 * @postcondition this.name == name AND this.quantity == quantity AND
	 *                this.ingredientMeasurementType == ingredientMeasurementType
	 * 
	 * @param name                      the name of the ingredient
	 * @param quantity                  the quantity of the ingredient in the pantry
	 * @param ingredientMeasurementType the type of the ingredient
	 */
	public Ingredient(String name, int quantity, Measurement ingredientMeasurementType) {
		if (name == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_INGREDIENT_NAME);
		}
		if (name.isBlank() | name.isEmpty()) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.BLANK_OR_EMPTY_INGREDIENT_NAME);
		}
		if (quantity < 0) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.QUANTITY_BELOW_ZERO);
		}
		if (ingredientMeasurementType == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_INGREDIENT_MESUMENT_TYPE);
		}
		this.name = name;
		this.quantity = quantity;
		this.ingredientMeasurementType = ingredientMeasurementType;
		this.ingredientMeasurementString = ingredientMeasurementType.getAbbrev();
	}

	/**
	 * returns the name of the ingredient
	 * 
	 * @return the name
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * returns the type of the ingredient
	 * 
	 * @return the ingredientMeasurementType
	 */
	public Measurement getIngredientMeasurementType() {
		return this.ingredientMeasurementType;
	}

	/**
	 * Sets the ingredient measurement string.
	 * 
	 * @precondition none
	 * @postcondition this.ingredientMeasurementString.equals(ingredientMeasurementString)
	 * 
	 * @param ingredientMeasurementString the ingredientMeasurementString to set
	 */
	public void setIngredientMeasurementString(String ingredientMeasurementString) {
		this.ingredientMeasurementString = ingredientMeasurementString;
	}

	/**
	 * returns the quantity of the ingredient
	 * 
	 * @return the quantity
	 */
	public int getQuantity() {
		return this.quantity;
	}

	/**
	 * sets the name of the ingredient
	 * 
	 * @precondition name != null AND !name.isBlank() AND !name.isEmpty()
	 * @postcondition this.name == name
	 * 
	 * @param name the name to set
	 */
	public void setName(String name) {
		if (name == null) {
			throw new NullPointerException(Utilities.ExceptionMessages.NULL_INGREDIENT_NAME);
		}
		if (name.isBlank() | name.isEmpty()) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.BLANK_OR_EMPTY_INGREDIENT_NAME);
		}

		this.name = name;
	}

	/**
	 * sets the quantity of the ingredient
	 * 
	 * @precondition quantity >= 0
	 * @postcondition this.quantity == quantity
	 * 
	 * @param quantity the quantity to set
	 */
	public void setQuantity(int quantity) {
		if (quantity < 0) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.QUANTITY_BELOW_ZERO);
		}

		this.quantity = quantity;
	}

	/**
	 * sets the measurement type of the ingredient
	 * 
	 * @precondition ingredientMeasurementType != null
	 * @postcondition this.ingredientMeasurementType == ingredientMeasurementType
	 * 
	 * @param ingredientMeasurementType the ingredientMeasurementType to set
	 */
	public void setIngredientMeasurementType(Measurement ingredientMeasurementType) {
		if (ingredientMeasurementType == null) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.NULL_INGREDIENT_MESUMENT_TYPE);
		}
		this.ingredientMeasurementType = ingredientMeasurementType;
	}

	/**
	 * Updates the measurement type after serialize. TODO: Test this method
	 * 
	 * @precondition none
	 * @postcondition this.ingredientMeasurementType == Measurement if
	 *                Measurement.getAbbrev() == ingredientMeasurementString
	 * 
	 */
	public void updateIngredientMeasurementType() {
		for (Measurement measure : Measurement.values()) {
			if (measure.getAbbrev().equals(this.ingredientMeasurementString)) {
				this.ingredientMeasurementType = measure;
				return;
			}
		}

		throw new IllegalArgumentException(this.ingredientMeasurementString + " is not a valid measurement.");
	}

	@Override
	public String toString() {

		if (this.ingredientMeasurementType == Measurement.QUANTITY) {
			String ingredientString = String.valueOf(this.quantity) + " " + this.name;
			if (this.quantity > 1) {
				return ingredientString + "'s";
			}

			return ingredientString;
		}

		return String.valueOf(this.quantity) + this.ingredientMeasurementType.getAbbrev() + " of " + this.name;
	}
}
