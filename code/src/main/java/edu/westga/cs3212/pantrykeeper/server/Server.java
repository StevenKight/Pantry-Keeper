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
	 */
	public static void sendRequest(String message) {
		Context context = ZMQ.context(1);

		// Socket to talk to server
		System.out.println("Connecting to server");

		Socket socket = context.socket(ZMQ.REQ);
		socket.connect("tcp://127.0.0.1:5555");

		socket.send(message);
		System.out.println("Sending message");
		socket.close();
		context.term();
		System.out.println("Connection closed");
	}

	/**
	 * receives a message over the socket connection
	 * 
	 * @return String the message received
	 */
	public static String receiveRequest() {
		String message = "";
		Context context = ZMQ.context(1);

		// Socket to talk to server
		System.out.println("Connecting to server");

		Socket socket = context.socket(ZMQ.REQ);
		socket.connect("tcp://127.0.0.1:5555");
		System.out.println("Socket connected");

		while (!Thread.currentThread().isInterrupted()) {
			// Block until a message is received
			byte[] reply = socket.recv(0);

			message = new String(reply, ZMQ.CHARSET);
		}
		socket.close();
		context.term();
		System.out.println("Server - exiting");
		return message;
	}

}
