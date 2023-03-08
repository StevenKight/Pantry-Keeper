package edu.westga.cs3212.pantrykeeper.model;

import java.util.HashMap;
import java.util.Map;

/**
 * The Measurement class
 * 
 * @author Garrett Brenner
 * @version Spring 2023
 *
 */
public enum Measurement {
	OUNCE("oz."), GRAM("gr."), QUANTITY("quant.");
	
	private static final Map<String, Measurement> MAP = new HashMap<>(values().length, 1);

	static {
		for (Measurement condition : values()) {
			MAP.put(condition.abbrev, condition);
		}
	}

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
	
	/**
	 * Replaces Value of
	 * 
	 * @param name name of condition
	 * @return Condition the condition
	 */
	public static Measurement of(String name) {
		Measurement result = MAP.get(name);
		
		return result;
	}
}
