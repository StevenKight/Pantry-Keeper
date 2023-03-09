package edu.westga.cs3212.pantrykeeper.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.HashMap;

import org.zeromq.ZMQ.Socket;

import com.google.gson.Gson;

import edu.westga.cs3212.pantrykeeper.model.Utilities.SQLConstants;
import edu.westga.cs3212.pantrykeeper.server.Response;
import edu.westga.cs3212.pantrykeeper.server.Server;
import edu.westga.cs3212.pantrykeeper.server.UserRequest;

/**
 * Class for managing the connection to the server.
 * 
 * @author Steven Kight
 * @version Spring 2023
 */
public class ConnectionManager {

	/**
	 * Load the connection to the server.
	 * 
	 * @return The connection to the database if available
	 * 
	 * @author Steven Kight
	 * @version Spring 2023
	 * @throws SQLException
	 * 
	 */
	private static Connection connectDatabase() throws SQLException {
		String databaseFile = System.getProperty("user.dir") + "/server/sqlite/" + SQLConstants.DATABASE_DB;

		Connection connection = null;

		connection = DriverManager.getConnection("jdbc:sqlite:/" + databaseFile);

		return connection;
	}

	/**
	 * Checks if user is authorized
	 * 
	 * @param user     username of user
	 * @param password password of user
	 * @return boolean true if authorized false if not
	 */
	public static boolean authorize(String user, String password) {

//		HashMap<String, String> credentials = new HashMap<String, String>();
//		credentials.put("username", user);
//		credentials.put("password", password);

		UserRequest content = new UserRequest();
		content.setType(Utilities.RequestTypes.AUTHORIZE);
		content.setUser(user);
		content.setPassword(password);

		Gson gson = new Gson();
		String json = gson.toJson(content);

//		Socket socket = Server.sendRequest(json);
//		String returnMessage = Server.receiveRequest(socket);
		
		
		Response response = gson.fromJson(sendAndRecieve(json), Response.class);

		if (Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.AUTHORIZED) {
			return true;
		}
		return false;
	}

	private static String sendAndRecieve(String json) {
		Socket socket = Server.sendRequest(json);
		String returnMessage = Server.receiveRequest(socket);

		return returnMessage;
	}

	/**
	 * Checks if user exists
	 * 
	 * @param username username of user
	 * @return boolean true if exists false if not
	 */
	public static boolean checkIfUserExists(String username) {
//		HashMap<String, String> userData = new HashMap<String, String>();
//
//		userData.put("username", username);
//		userData.put("password", "");

		UserRequest content = new UserRequest();
		content.setType(Utilities.RequestTypes.CHECK_USER);
		content.setUser(username);
		content.setPassword("");

		Gson gson = new Gson();
		String json = gson.toJson(content);
//
//		Socket socket = Server.sendRequest(json);
//		String returnMessage = Server.receiveRequest(socket);

		Response response = gson.fromJson(sendAndRecieve(json), Response.class);

		if (Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.SUCCESS) {
			return true;
		}
		return false;

	}

	/**
	 * Creates a user
	 * 
	 * @param username username of user
	 * @param password password of user
	 * @return boolean true if added false if not
	 */
	public static boolean insertUser(String username, String password) {
//		HashMap<String, String> userData = new HashMap<String, String>();
//
//		userData.put("username", username);
//		userData.put("password", password);

		UserRequest content = new UserRequest();
		content.setType(Utilities.RequestTypes.CREATE_USER);
		content.setUser(username);
		content.setPassword(password);

		Gson gson = new Gson();
		String json = gson.toJson(content);
//
//		Socket socket = Server.sendRequest(json);
//		String returnMessage = Server.receiveRequest(socket);

		Response response = gson.fromJson(sendAndRecieve(json), Response.class);

		if (Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.SUCCESS) {
			return true;
		}
		return false;

	}

	/**
	 * Executes an SQL statement on the connection
	 * 
	 * @param sql The string SQL statement to execute
	 * 
	 * @return A list of rows with the values within being objects.
	 * 
	 * @throws SQLException
	 * 
	 * @author Steven Kight
	 * @version Spring 2023
	 * 
	 */
//	public static ArrayList<Object[]> retreiveDataSQL(String sql) throws SQLException {
//
//		try (Connection connection = connectDatabase()) {
//
//			Statement stmt = connection.createStatement();
//			ResultSet rs = stmt.executeQuery(sql);
//
//			int columnCount = rs.getMetaData().getColumnCount();
//			ArrayList<Object[]> rows = new ArrayList<Object[]>();
//
//			while (rs.next()) {
//				Object[] row = new Object[columnCount];
//				for (int i = 1; i <= columnCount; i++) {
//					row[i - 1] = getColumn(i, rs);
//				}
//
//				rows.add(row);
//			}
//
//			return rows;
//		}
//	}

	/**
	 * Executes an SQL statement that inserts, deletes, or alters data on the
	 * connection.
	 * 
	 * @param sql The string SQL statement to execute
	 * 
	 * @return True if the operation is completed, false otherwise
	 * 
	 * @throws SQLException
	 * 
	 * @author Steven Kight
	 * @version Spring 2023
	 * 
	 */
	public static boolean alterDataSQL(String sql) throws SQLException {

		try (Connection connection = connectDatabase(); PreparedStatement stmt = connection.prepareStatement(sql);) {
			stmt.executeUpdate();
			return true;

		}
	}

	/*
	 * Gets the value in the given ResultSet at the given column index and next row.
	 * 
	 * @post columnNumber >= 1
	 * 
	 * @param columnNumber The column number.
	 * 
	 * @param rs The result set of the query.
	 * 
	 * @return The object within the given column.
	 * 
	 * @author Steven Kight
	 * 
	 * @version Spring 2023
	 * 
	 */
//	private static Object getColumn(int columnNumber, ResultSet rs) throws SQLException {
//		Object result = null;
//
//		ResultSetMetaData rsmd = rs.getMetaData();
//		int type = rsmd.getColumnType(columnNumber);
//
//
//		switch (type) {
//		case Types.CHAR:
//		case Types.VARCHAR:
//		case Types.LONGVARCHAR:
//			result = rs.getString(columnNumber);
//			break;
//
//		case Types.INTEGER:
//			result = rs.getInt(columnNumber);
//			break;
//
//            case Types.INTEGER:
//                result = rs.getInt(columnNumber);
//                break;
//                
//            default:
//            	throw new SQLException("Unknown datatype.");
//        }
//
//
//		case Types.DOUBLE:
//			result = rs.getDouble(columnNumber);
//			break;
//		}
//
//	return result;
//}

}
