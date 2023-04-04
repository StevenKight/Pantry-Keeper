package edu.westga.cs3212.pantrykeeper.test.server;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.server.UserRequest;

class TestUserRequest {

	@Test
	void testValidRequest() {
		UserRequest test = new UserRequest();
		test.setUser("TestUser");
		test.setPassword("TestPass");

		assertAll(() -> {
			assertEquals("TestUser", test.getUser());
			assertEquals("TestPass", test.getPassword());
		});
	}

}
