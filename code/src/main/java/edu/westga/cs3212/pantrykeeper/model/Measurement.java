package edu.westga.cs3212.pantrykeeper.model;

/**
 * The Measurement class
 * 
 * @author Garrett Brenner
 * @version Spring 2023
 *
 */
public enum Measurement {
	OUNCE("oz."), GRAM("gr."), QUANTITY("quant.");

	private final String abbrev;

	Measurement(String abbrev) {
		this.abbrev = abbrev;
	}

	/**
	 * Getter for abbreviation field
	 * 
	 * @return String abbreviation
	 */
	public String getAbbrev() {
		return this.abbrev;
	}
}
