package edu.westga.cs3212.pantrykeeper.test.loginmanager;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.ConnectionManager;
import edu.westga.cs3212.pantrykeeper.model.LoginManager;

class TestLoggout {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		ConnectionManager.setCommunicationServer();
		ConnectionManager.enableTesting();
		LoginManager.loggout();
	}

	@Test
	void test() {
		LoginManager test = new LoginManager();
		assertEquals("", LoginManager.getUsername());
		LoginManager.authorizeUser("t", "t");
		assertEquals("t", LoginManager.getUsername());
		LoginManager.loggout();
		assertEquals("", LoginManager.getUsername());
	}

}
