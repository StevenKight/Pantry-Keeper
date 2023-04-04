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
public class Server extends Communication {

	/**
	 * Sends a message using a socket connection
	 * 
	 * @param message the message to send
	 * @return Socket the socket used to send the message
	 */
	public String sendReceive(String message) {
		Context context = ZMQ.context(1);

		// Socket to talk to server
		Socket socket = context.socket(ZMQ.REQ);
		socket.connect("tcp://127.0.0.1:5556"); // FIXME: Change back to 5555 here and in server

		socket.send(message);

		String response = "";

		while (!Thread.currentThread().isInterrupted()) {
			// Block until a message is received
			byte[] reply = socket.recv(0);
			response = new String(reply, ZMQ.CHARSET);
			break;
		}
		socket.close();
		return response;
	}
}
