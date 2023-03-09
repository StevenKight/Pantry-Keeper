package edu.westga.cs3212.pantrykeeper.server;

/**
 * Request abstract class
 * 
 * @author Gavin Coppola
 * @version Spring 2023
 *
 */
public class Request {
	private String type;

	/**
	 * Getter for type
	 * 
	 * @return String the type
	 */
	public String getType() {
		return this.type;
	}

	/**
	 * Setter for type
	 * 
	 * @param type the type
	 */
	public void setType(String type) {
		this.type = type;
	}
}
