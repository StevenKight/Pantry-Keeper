package edu.westga.cs3212.pantrykeeper.server;

/**
 * The Class Communication.
 * 
 * @author Steven Kight
 * @version Spring 2023
 */
public abstract class Communication {

	/**
	 * Sends and receives data from server.
	 * 
	 * @param message The message to send.
	 * @return The response from the server.
	 */
	public abstract String sendReceive(String message);

}
