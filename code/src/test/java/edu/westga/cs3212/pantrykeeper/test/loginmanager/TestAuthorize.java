package edu.westga.cs3212.pantrykeeper.test.loginmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.LoginManager;

class TestAuthorize {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.setCommunicationServer();
		ConnectionManager.enableTesting();
	}

	@ParameterizedTest
	@CsvSource(value = { "null, null, 'both null'", "null, 'Kight', 'null username'",
			"'Steven', null, 'null password'" }, nullValues = { "null" })
	void testNullCredentials(String username, String password, String testName) {
		assertThrows(IllegalArgumentException.class, () -> LoginManager.authorizeUser(username, password));
	}

	@ParameterizedTest
	@CsvSource(value = { "'test', 'Kight', 'unknown username'",
			"'Steven', 'test', 'incorrect password'" }, nullValues = { "null" })
	void testInvalidCredentials(String username, String password, String testName) throws SQLException {
		assertFalse(LoginManager.authorizeUser(username, password));
	}

	@Test
	void testValidCrednetials() throws SQLException {
		assertTrue(LoginManager.authorizeUser("t", "t"));
	}

}
