package edu.westga.cs3212.pantrykeeper.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import org.zeromq.ZMQ.Socket;

import com.google.gson.Gson;

import edu.westga.cs3212.pantrykeeper.model.Utilities.SQLConstants;
import edu.westga.cs3212.pantrykeeper.server.IngredientRequest;
import edu.westga.cs3212.pantrykeeper.server.IngredientResponse;
import edu.westga.cs3212.pantrykeeper.server.Request;
import edu.westga.cs3212.pantrykeeper.server.Response;
import edu.westga.cs3212.pantrykeeper.server.Server;
import edu.westga.cs3212.pantrykeeper.server.UserRequest;

/**
 * Class for managing the connection to the server.
 * 
 * @author Steven Kight
 * @version Spring 2023
 * TODO: Refactor isTest if statements out
 */
public class ConnectionManager {
	
	private static boolean isTest;
	
	public static void enableTesting() {
		isTest = true;
	}
	
	// True server for running >>

	/**
	 * Checks if user is authorized
	 * 
	 * @param user     username of user
	 * @param password password of user
	 * @return boolean true if authorized false if not
	 */
	public static boolean authorize(String user, String password) {
		
		if (isTest) {
			String query = Utilities.SQLConstants.SELECT_SPECIFIC_USER;
			try {
				ArrayList<Object[]> rows = retreiveDataSQL(String.format(query, user));
				for(Object[] row : rows) {
					String username = (String) row[0];
					
					if (username.equals(user)) {
						String actualPassword = (String) row[0];
						return actualPassword.equals(password);
					}
				}
				
				return false;
			} catch (SQLException e) {
				return false;
			}
		}
		
		UserRequest content = new UserRequest();
		content.setType(Utilities.RequestTypes.AUTHORIZE);
		content.setUser(user);
		content.setPassword(password);

		Gson gson = new Gson();

		Response response = gson.fromJson(sendAndRecieve(createJson(content, gson)), Response.class);

		if (Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.AUTHORIZED) {
			return true;
		}
		return false;
	}

	/**
	 * Checks if user exists
	 * 
	 * @param username username of user
	 * @return boolean true if exists false if not
	 */
	public static boolean checkIfUserExists(String username) {
		
		if (isTest) {
			String query = Utilities.SQLConstants.SELECT_SPECIFIC_USER;
			try {
				return retreiveDataSQL(String.format(query, username)).size() == 1;
			} catch (SQLException e) {
				return false;
			}
		}

		UserRequest content = new UserRequest();
		content.setType(Utilities.RequestTypes.CHECK_USER);
		content.setUser(username);
		content.setPassword("");

		Gson gson = new Gson();

		Response response = gson.fromJson(sendAndRecieve(createJson(content, gson)), Response.class);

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
		
		if (isTest) {
			String query = Utilities.SQLConstants.INSERT_USER;
			try {
				return alterDataSQL(String.format(query, username, password));
			} catch (SQLException e) {
				return false;
			}
		}
		
		UserRequest content = new UserRequest();
		content.setType(Utilities.RequestTypes.CREATE_USER);
		content.setUser(username);
		content.setPassword(password);

		Gson gson = new Gson();

		Response response = gson.fromJson(sendAndRecieve(createJson(content, gson)), Response.class);

		if (Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.SUCCESS) {
			return true;
		}
		return false;

	}
	
	public static boolean addIngredient(Ingredient newIngredient) {
		
		if (isTest) {
			String query = Utilities.SQLConstants.INSERT_INGREDIENTS_FOR_USER;
			query = String.format(query, newIngredient.getName(), newIngredient.getQuantity(), 
					newIngredient.getIngredientMeasurementType().getAbbrev(), LoginManager.getUsername());
			try {
				return alterDataSQL(query);
			} catch (SQLException e) {
				return false;
			}
		}
		
		IngredientRequest content = new IngredientRequest();
		content.setType(Utilities.RequestTypes.ADD_INGREDIENT);
		content.setUser(LoginManager.getUsername());
		content.setIngredient(newIngredient);

		Gson gson = new Gson();

		Response response = gson.fromJson(sendAndRecieve(createJson(content, gson)), Response.class);
		
		return Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.SUCCESS;
	}
	
	public static boolean doesIngredientExist(Ingredient ingredient) {
		
		if (isTest) {
			String query = Utilities.SQLConstants.SELECT_SPECIFIC_INGREDIENTS;
			query = String.format(query, ingredient.getName(), ingredient.getQuantity(), 
					ingredient.getIngredientMeasurementType(), LoginManager.getUsername());
			try {
				return retreiveDataSQL(query).size() >= 1;
			} catch (SQLException e) {
				return false;
			}
		}
		
		IngredientRequest content = new IngredientRequest();
		content.setType(Utilities.RequestTypes.CHECK_INGREDIENT);
		content.setUser(LoginManager.getUsername());
		content.setIngredient(ingredient);

		Gson gson = new Gson();

		Response response = gson.fromJson(sendAndRecieve(createJson(content, gson)), Response.class);

		return Integer.parseInt(response.getCode()) == Utilities.ResponseCodes.EXISTS;
	}
	
	public static List<Ingredient> loadAllUserIngredients() {
		
		if (isTest) {
			String query = Utilities.SQLConstants.SELECT_INGREDIENTS_FOR_USER;
			query = String.format(query, LoginManager.getUsername());
			try {
				ArrayList<Object[]> rows = retreiveDataSQL(query);
				List<Ingredient> ingredients = new ArrayList<Ingredient>();
				
				for(Object[] row : rows) {
					String name = (String) row[0];
					int quantity = (int) row[1];
					String measurementAbbrev = (String) row[2];
					
					ingredients.add(new Ingredient(name, quantity, Measurement.of(measurementAbbrev)));
				}
				
				return ingredients;
				
			} catch (SQLException e) {
				return new ArrayList<Ingredient>();
			}
		}
		
		IngredientRequest content = new IngredientRequest();
		content.setType(Utilities.RequestTypes.GET_INGREDIENTS);
		content.setUser(LoginManager.getUsername());

		Gson gson = new Gson();

		IngredientResponse response = gson.fromJson(sendAndRecieve(createJson(content, gson)),
				IngredientResponse.class);

		List<Ingredient> ingredientsResponse = response.getIngredients();
		
		for (Ingredient curr : ingredientsResponse) {
			curr.updateIngredientMeasurementType();
		}
		
		return ingredientsResponse;
	}

	private static String createJson(Request request, Gson gson) {
		String json = gson.toJson(request);

		return json;

	}
	
	private static String sendAndRecieve(String json) {
		Socket socket = Server.sendRequest(json);
		String returnMessage = Server.receiveRequest(socket);

		return returnMessage;
	}

	// Mock server for testing >>
	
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
	public static ArrayList<Object[]> retreiveDataSQL(String sql) throws SQLException {

		try (Connection connection = connectDatabase()) {

			Statement stmt = connection.createStatement();
			ResultSet rs = stmt.executeQuery(sql);

			int columnCount = rs.getMetaData().getColumnCount();
			ArrayList<Object[]> rows = new ArrayList<Object[]>();

			while (rs.next()) {
				Object[] row = new Object[columnCount];
				for (int i = 1; i <= columnCount; i++) {
					row[i - 1] = getColumn(i, rs);
				}

				rows.add(row);
			}

			return rows;
		}
	}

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
	private static Object getColumn(int columnNumber, ResultSet rs) throws SQLException {
		Object result = null;

		ResultSetMetaData rsmd = rs.getMetaData();
		int type = rsmd.getColumnType(columnNumber);


		switch (type) {
			case Types.CHAR:
			case Types.VARCHAR:
			case Types.LONGVARCHAR:
				result = rs.getString(columnNumber);
				break;
	
			case Types.INTEGER:
				result = rs.getInt(columnNumber);
				break;
                
            default:
            	throw new SQLException("Unknown datatype.");
		}

		return result;
	}

}
