package edu.westga.cs3212.pantrykeeper.test.server;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

import edu.westga.cs3212.pantrykeeper.model.Utilities;
import edu.westga.cs3212.pantrykeeper.server.Response;

class TestResponse {

	@Test
	void testValidResponse() {
		Response test = new Response();
		Map<String, String> testMap = new HashMap<String, String>();
		test.setCode(Integer.toString(Utilities.ResponseCodes.AUTHORIZED));
		test.setContent(testMap);

		assertAll(() -> {
			assertEquals(Integer.toString(Utilities.ResponseCodes.AUTHORIZED), test.getCode());
			assertEquals(testMap, test.getContent());
		});
	}

}
