package edu.westga.cs3212.pantrykeeper.test.server;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.Utilities;
import edu.westga.cs3212.pantrykeeper.server.Request;

class TestRequest {

	@Test
	void testValidRequest() {
		Request test = new Request();
		test.setType(Integer.toString(Utilities.ResponseCodes.AUTHORIZED));

		assertEquals(Integer.toString(Utilities.ResponseCodes.AUTHORIZED), test.getType());
	}

}
