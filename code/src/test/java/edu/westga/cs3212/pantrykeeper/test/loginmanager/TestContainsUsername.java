package edu.westga.cs3212.pantrykeeper.test.loginmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.LoginManager;

class TestContainsUsername {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.setCommunicationServer();
		ConnectionManager.enableTesting();
	}

	@Test
	void testContainsUsername() throws SQLException {
		assertTrue(LoginManager.containsUsername("Test"));
	}

	@Test
	void testNotContainsUsername() throws SQLException {
		assertFalse(LoginManager.containsUsername("iaoedjufraed;fikljasdfjae"));
	}

}
