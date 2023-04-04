package edu.westga.cs3212.pantrykeeper.test.loginmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.LoginManager;

class TestCreateAccount {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.setCommunicationServer();
		ConnectionManager.enableTesting();
	}

	@AfterEach
	void removeUser() throws SQLException {
		String sql = "DELETE FROM Users WHERE username = 'TestUser'";
		ConnectionManager.alterDataSQL(sql);
	}

	@Test
	void testValidInput() {
		assertTrue(LoginManager.createAccount("TestUser", "Testpass"));
	}

	@ParameterizedTest
	@CsvSource({ "'', 'password'", "'TestUserName', ''", "'', ''", "'Test', 'test" })
	void testInvalidInput(String user, String pass) throws SQLException {
		assertFalse(LoginManager.createAccount(user, pass));
	}
	
	@Test
	void testDuplicateInput() {
		LoginManager.createAccount("TestUser", "Testpass");
		assertFalse(LoginManager.createAccount("TestUser", "Testpass"));
	}
}
