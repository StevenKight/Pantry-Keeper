package edu.westga.cs3212.pantrykeeper.model;

/**
 * The Measurement class
 * 
 * @author Garrett Brenner
 * @version Spring 2023
 *
 */
public enum Measument {
	OUNCE("oz."), GRAM("gr."), QUANTITY("quant.");

	public final String abbrev;

	Measument(String abbrev) {
		this.abbrev = abbrev;
	}
}
