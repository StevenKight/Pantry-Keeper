import json

from database import database_handler

RESPONSE_CODES = {
    "authorized": 200,
    "success": 201,
    "unauthorized": 401,
    "info_not_found": 404,
    "server_error": 500,
}

<<<<<<< HEAD

=======
>>>>>>> main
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
            return RESPONSE_CODES["authorized"]
        return RESPONSE_CODES["unauthorized"]

    def format_response(self):
        responseDictionairy = {
            "code": f"{self._process_request()}",
            "content": {
                "none": "none",
            },
        }
        print(responseDictionairy)
        return json.dumps(responseDictionairy)


<<<<<<< HEAD
class CheckUserRequest:
    def __init__(self, json_file):
        if json_file is None:
            raise Exception("Must be provided JSON data")
        self.databaseConnection = database_handler.DatabaseHandler().connect_to_database()
        data = json.loads(json_file)
        if data.get("username") is None:
            raise Exception("JSON data does not have required information")
        self.username = data["username"]

    def _process_request(self):
        if database_handler.DatabaseHandler().does_user_exist(self.databaseConnection, self.username):
            return RESPONSE_CODES["success"]
        return RESPONSE_CODES["info_not_found"]

    def format_response(self):
        responseDictionairy = {
            "code": f"{self._process_request()}",
            "content": {
                "none": "none",
            },
        }
        print(responseDictionairy)
        return json.dumps(responseDictionairy)

class AddUserRequest:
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
        if database_handler.DatabaseHandler().add_user(self.databaseConnection, self.username, self.password):
            return RESPONSE_CODES["success"]
        return RESPONSE_CODES["info_not_found"]

    def format_response(self):
        responseDictionairy = {
            "code": f"{self._process_request()}",
            "content": {
                "none": "none",
            },
        }
        print(responseDictionairy)
        return json.dumps(responseDictionairy)

=======
>>>>>>> main
class IngredientsRequest:
    pass
