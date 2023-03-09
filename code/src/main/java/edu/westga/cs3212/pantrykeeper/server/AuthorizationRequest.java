package edu.westga.cs3212.pantrykeeper.server;

/**
 * Class for client's content
 * 
 * @author Gavin Coppola
 * @version Spring 2023
 */
public class AuthorizationRequest extends Request{

	private String username;
	private String password;

//	/**
//	 * Getter for Type
//	 *
//	 * @return String type
//	 */
//	public String getType() {
//		return this.type;
//	}
//
//	/**
//	 * Setter for type
//	 * 
//	 * @param type type to set
//	 */
//	public void setType(String type) {
//		this.type = type;
//	}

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

	/**
	 * Getter for password
	 * 
	 * @return String password of creds
	 */
	public String getPassword() {
		return this.password;
	}

	/**
	 * Setter for password
	 * 
	 * @param password password to set
	 */
	public void setPassword(String password) {
		this.password = password;
	}
}
