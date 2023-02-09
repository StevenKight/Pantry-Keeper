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

	public final String abbrev;

	Measurement(String abbrev) {
		this.abbrev = abbrev;
	}
}
