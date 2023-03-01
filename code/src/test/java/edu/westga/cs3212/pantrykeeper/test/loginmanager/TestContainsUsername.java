package edu.westga.cs3212.pantrykeeper.test.loginmanager;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;

import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.LoginManager;

class TestContainsUsername {

	@Test
	void testContainsUsername() throws SQLException {
		assertTrue(LoginManager.containsUsername("Test"));
	}
	
	@Test 
	void testNotContainsUsername() throws SQLException {
		assertFalse(LoginManager.containsUsername("iaoedjufraed;fikljasdfjae"));
	}

}
