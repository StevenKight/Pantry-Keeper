package edu.westga.cs3212.pantrykeeper.server;

import java.util.Map;

/**
 * Response class
 * 
 * @author Gavin Coppola
 * @version Spring 2023
 *
 */
public class Response {
	private String code;
	private Map<String, String> content;

	/**
	 * Gets the response code
	 * 
	 * @return String code
	 */
	public String getCode() {
		return this.code;
	}

	/**
	 * Sets the code
	 * 
	 * @param code code to set
	 */
	public void setCode(String code) {
		this.code = code;
	}

	/**
	 * Gets content of response
	 * 
	 * @return Map content
	 */
	public Map<String, String> getContent() {
		return this.content;
	}

	/**
	 * Sets the content of the response
	 * 
	 * @param content content to set
	 */
	public void setContent(Map<String, String> content) {
		this.content = content;
	}
}
