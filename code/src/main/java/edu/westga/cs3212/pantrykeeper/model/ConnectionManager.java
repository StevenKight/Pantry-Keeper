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

import org.sqlite.SQLiteException;

import edu.westga.cs3212.pantrykeeper.model.Utilities.SQLConstants;;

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
	 * 
	 */
	private static Connection connectDatabase() {
		String databaseFile = System.getProperty("user.dir") + "/server/sqlite/" + SQLConstants.DATABASE_DB;

		Connection connection = null;

		try {
			connection = DriverManager.getConnection("jdbc:sqlite:/" + databaseFile);
		} catch (Exception exception) {
			System.err.println(exception.getClass().getName() + ": " + exception.getMessage());
			System.exit(0);
		}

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
	 * Executes an SQL statement that inserts, deletes, or alters data on the connection.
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
	
		try (Connection connection = connectDatabase();
				PreparedStatement stmt = connection.prepareStatement(sql);) {
				stmt.executeUpdate();
				return true;
		}
		catch (SQLiteException e)
		{
			System.err.print(e);
			return false;
		}
	}

	/*
	 * Gets the value in the given ResultSet at the given column index and next row.
	 * 
	 * @post columnNumber >= 1
	 * 
	 * @param columnNumber The column number.
	 * @param rs The result set of the query.
	 * 
	 * @return The object within the given column.
	 * 
	 * @author Steven Kight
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

            case Types.NUMERIC:
            case Types.DECIMAL:
                result = rs.getBigDecimal(columnNumber);
                break;

            case Types.BIT:
                result = rs.getBoolean(columnNumber);
                break;

            case Types.TINYINT:
                result = rs.getByte(columnNumber);
                break;

            case Types.SMALLINT:
                result = rs.getShort(columnNumber);
                break;

            case Types.INTEGER:
                result = rs.getInt(columnNumber);
                break;

            case Types.BIGINT:
                result = rs.getLong(columnNumber);
                break;

            case Types.REAL:
            case Types.FLOAT:
                result = rs.getFloat(columnNumber);
                break;

            case Types.DOUBLE:
                result = rs.getDouble(columnNumber);
                break;

            case Types.BINARY:
            case Types.VARBINARY:
            case Types.LONGVARBINARY:
                result = rs.getBytes(columnNumber);
                break;

            case Types.DATE:
                result = rs.getDate(columnNumber);
                break;

            case Types.TIME:
                result = rs.getTime(columnNumber);
                break;

            case Types.TIMESTAMP:
                result = rs.getTimestamp(columnNumber);
                break;
        }

        return result;
    }

}
