package edu.westga.cs3212.pantrykeeper.server;

import org.zeromq.ZMQ;
import org.zeromq.ZMQ.Context;
import org.zeromq.ZMQ.Socket;

/**
 * Server class
 * 
 * @author Gavin Coppola
 * @version Spring 2023
 */
public class Server extends Thread {
	/**
	 * Sends a message using a socket connection
	 * 
	 * @param message the message to send
	 * @return Socket the socket used to send the message
	 */

	public static Socket sendRequest(String message) {
		Context context = ZMQ.context(1);

		// Socket to talk to server
		System.out.println("Connecting to server");

		Socket socket = context.socket(ZMQ.REQ);
		socket.connect("tcp://127.0.0.1:5555");

		socket.send(message);
		System.out.println("Sending message");

		return socket;
	}

	/**
	 * receives a message over the socket connection
	 * 
	 * @param socket the socket used to send a message
	 * @return String the message received
	 */
	public static String receiveRequest(Socket socket) {
		String message = "";

		System.out.println("Attempting to receive");
		while (!Thread.currentThread().isInterrupted()) {
			// Block until a message is received
			byte[] reply = socket.recv(0);
			System.out.println("Received");
			message = new String(reply, ZMQ.CHARSET);
			System.out.println(message);
			break;
		}
		socket.close();
		return message;
	}
}
