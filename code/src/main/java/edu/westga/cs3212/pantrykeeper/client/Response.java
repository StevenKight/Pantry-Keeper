package edu.westga.cs3212.pantrykeeper.client;

import java.util.Map;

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
	 * 
	 * @param code
	 */
	public void setCode(String code) {
		this.code = code;
	}

	/**
	 * 
	 * @return
	 */
	public Map<String, String> getContent() {
		return this.content;
	}

	/**
	 * 
	 * @param content
	 */
	public void setContent(Map<String, String> content) {
		this.content = content;
	}
}
