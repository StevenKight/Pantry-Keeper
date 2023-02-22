import json
import utilities.response_code

import database_handler

RESPONSE_CODES = {
    "authorized": 200,
    "success": 201,
    "unauthorized": 401,
    "info_not_found": 404,
    "server_error": 500,
}


class AuthorizeRequest:
    def __init__(self, json_file):
        if json_file is None:
            raise Exception("Must be provided JSON data")
        self.databaseConnection = database_handler.DatabaseHandler().connect_to_database()
        data = json.loads(json_file)
        if data.get("username") is None and data.get("password") is None:
            raise Exception("JSON data does not have required information")
        self.username = data["username"]
        self.password = data["password"]

    def _process_request(self):
        if database_handler.DatabaseHandler().is_user_authorized(self.databaseConnection, self.username, self.password):
            print("authed")
            return RESPONSE_CODES["authorized"]
        print("unauthed")
        return RESPONSE_CODES["unauthorized"]

    def format_response(self):
        responseDictionairy = {
            "code": f"{self._process_request()}",
            "content": "none",
        }
        print(responseDictionairy)
        return json.dumps(responseDictionairy)


class IngredientsRequest:
    pass
