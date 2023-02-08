package edu.westga.cs3212.pantrykeeper.model;

/**
 * Class to define an ingredient object
 * 
 * @author Garrett Brenner
 * @version Spring 2023
 *
 */
public class Ingredient {

	private String name;
	private int quantity;
	private String ingredientMeasurementType;

	/**
	 * Constructor to define a new ingredient object
	 * 
	 * @precondition name != null AND !name.isBlank() AND !name.isEmpty() AND
	 *               quantity >= 0 AND ingredientMeasurementType != null AND
	 *               !ingredientMeasurementType.isBlank() AND
	 *               !ingredientMeasurementType.isEmpty()
	 *
	 * @postcondition this.name == name AND this.quantity == quantity AND
	 *                this.ingredientMeasurementType == ingredientMeasurementType
	 * 
	 * @param name           the name of the ingredient
	 * @param quantity       the quantity of the ingredient in the pantry
	 * @param ingredientType the type of the ingredient
	 */
	public Ingredient(String name, int quantity, String ingredientMeasurementType) {
		if (name.equals(null)) {
			throw new NullPointerException(Utilities.ExceptionMessages.NULL_INGREDIENT_NAME);
		}
		if (name.isBlank() || name.isEmpty()) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.BLANK_OR_EMPTY_INGREDIENT_NAME);
		}
		if (quantity < 0) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.QUANTITY_BELOW_ZERO);
		}
		if (ingredientMeasurementType.equals(null)) {
			throw new NullPointerException(Utilities.ExceptionMessages.NULL_INGREDIENT_MESUMENT_TYPE);
		}
		if (ingredientMeasurementType.isBlank() || ingredientMeasurementType.isEmpty()) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.BLANK_OR_EMPTY_INGREDIENT_INGREDIENT_TYPE);
		}
		this.name = name;
		this.quantity = quantity;
		this.ingredientMeasurementType = ingredientMeasurementType;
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
	public String getIngredientMeasurementType() {
		return this.ingredientMeasurementType;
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
		if (name.equals(null)) {
			throw new NullPointerException(Utilities.ExceptionMessages.NULL_INGREDIENT_NAME);
		}
		if (name.isBlank() || name.isEmpty()) {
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
	 * @precondition ingredientMeasurementType != null AND
	 *               !ingredientMeasurementType.isBlank() \ AND
	 *               !ingredientMeasurementType.isEmpty()
	 * @postcondition this.ingredientMeasurementType == ingredientMeasurementType
	 * 
	 * @param ingredientMeasurementType the ingredientMeasurementType to set
	 */
	public void setIngredientMeasurementType(String ingredientMeasurementType) {
		if (ingredientMeasurementType.equals(null)) {
			throw new NullPointerException(Utilities.ExceptionMessages.NULL_INGREDIENT_MESUMENT_TYPE);
		}
		if (ingredientMeasurementType.isBlank() || ingredientMeasurementType.isEmpty()) {
			throw new IllegalArgumentException(Utilities.ExceptionMessages.BLANK_OR_EMPTY_INGREDIENT_INGREDIENT_TYPE);
		}

		this.ingredientMeasurementType = ingredientMeasurementType;
	}
}
