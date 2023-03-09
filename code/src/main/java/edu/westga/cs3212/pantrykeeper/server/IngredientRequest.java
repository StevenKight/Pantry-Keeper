package edu.westga.cs3212.pantrykeeper.server;

/**
 * Request for ingredients
 * 
 * @author Gavin Coppola
 * @version Spring 2023
 *
 */

public class IngredientRequest extends Request {
	private String username;

	/**
	 * Getter for content
	 * 
	 * @return String user of creds
	 */
	public String getUser() {
		return this.username;
	}

	/**
	 * Setter for content
	 * 
	 * @param user user to set
	 */
	public void setUser(String user) {
		this.username = user;
	}
}
