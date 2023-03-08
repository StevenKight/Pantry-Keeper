package edu.westga.cs3212.pantrykeeper.test.loginmanager;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.LoginManager;

class TestLoggout {

	@Test
	void test() {
		assertNull(LoginManager.getUsername());
		LoginManager.authorizeUser("Test", "test");
		assertEquals("Test", LoginManager.getUsername());
		LoginManager.loggout();
		assertEquals("", LoginManager.getUsername());
	}

}
