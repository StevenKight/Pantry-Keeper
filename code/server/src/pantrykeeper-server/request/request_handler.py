import json

from database import database_handler

RESPONSE_CODES = {
    "authorized": 200,
    "success": 201,
    "failure": 400,
    "exists": 300,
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
            return RESPONSE_CODES["authorized"]
        return RESPONSE_CODES["unauthorized"]

    def format_response(self):
        response_dictionary = {
            "code": f"{self._process_request()}",
            "content": {
                "none": "none",
            },
        }
        return json.dumps(response_dictionary)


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
        return RESPONSE_CODES["exists"]

    def format_response(self):
        response_dictionary = {
            "code": f"{self._process_request()}",
            "content": {
                "none": "none",
            },
        }
        return json.dumps(response_dictionary)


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
        return RESPONSE_CODES["failure"]

    def format_response(self):
        response_dictionary = {
            "code": f"{self._process_request()}",
            "content": {
                "none": "none",
            },
        }
        return json.dumps(response_dictionary)


class GetIngredientsRequest:
    def __init__(self, json_file):
        if json_file is None:
            raise Exception("Must be provided JSON data")
        self.databaseConnection = database_handler.DatabaseHandler().connect_to_database()
        data = json.loads(json_file)
        if data.get("username") is None and data.get("password") is None:
            raise Exception("JSON data does not have required information")
        self.username = data["username"]

    def _process_request(self):
        # TODO: If recipe name is given, return all ingredients for that recipe and user
        return database_handler.DatabaseHandler().select_all_ingredients_for_user(self.databaseConnection,
                                                                                  self.username)

    def format_response(self):
        response_dictionary = {
            "code": f"{RESPONSE_CODES['success']}",
            "content": self._process_request(),
        }
        return json.dumps(response_dictionary)


class AddIngredientRequest:
    def __init__(self, json_file):
        if json_file is None:
            raise Exception("Must be provided JSON data")
        self.databaseConnection = database_handler.DatabaseHandler().connect_to_database()
        data = json.loads(json_file)
        if data.get("username") is None and data.get("password") is None:
            raise Exception("JSON data does not have required information")
        self.username = data["username"]
        self.ingredients = data["ingredient"]
        self.ingredient_name = data["ingredient"]["ingredientName"]
        self.ingredient_quantity = data["ingredient"]["quantity"]
        self.ingredient_type = data["ingredient"]["ingredientType"]

    def _process_request(self):
        if database_handler.DatabaseHandler.does_ingredient_exist(self.databaseConnection, self.username,
                                                                  self.ingredient_name):
            return RESPONSE_CODES["unauthorized"]
        # TODO: If recipe name is given, add ingredients for that recipe and user
        elif database_handler.DatabaseHandler().add_ingredient(self.databaseConnection,
                                                               self.username, self.ingredient_name,
                                                               self.ingredient_quantity, self.ingredient_type):
            return RESPONSE_CODES["success"]
        return RESPONSE_CODES["info_not_found"]

    def format_response(self):
        response_dictionary = {
            "code": f"{self._process_request()}",
            "content": {
                "none": "none",
            },
        }
        return json.dumps(response_dictionary)


class CheckIngredientRequest:
    def __init__(self, json_file):
        if json_file is None:
            raise Exception("Must be provided JSON data")
        self.databaseConnection = database_handler.DatabaseHandler().connect_to_database()
        data = json.loads(json_file)
        if data.get("username") is None and data.get("password") is None:
            raise Exception("JSON data does not have required information")
        self.username = data["username"]
        self.ingredients = data["ingredient"]
        self.ingredient_name = data["ingredient"]["ingredientName"]

    def _process_request(self):
        if database_handler.DatabaseHandler.does_ingredient_exist(self.databaseConnection, self.username,
                                                                  self.ingredient_name):
            return RESPONSE_CODES["exists"]

        return RESPONSE_CODES["unauthorized"]

    def format_response(self):
        response_dictionary = {
            "code": f"{self._process_request()}",
            "content": {
                "none": "none",
            },
        }
        return json.dumps(response_dictionary)


class CheckRecipeIngredientRequest:
    def __init__(self, json_file):
        if json_file is None:
            raise Exception("Must be provided JSON data")
        self.databaseConnection = database_handler.DatabaseHandler().connect_to_database()
        data = json.loads(json_file)
        if data.get("username") is None and data.get("password") is None:
            raise Exception("JSON data does not have required information")
        self.username = data["username"]
        self.recipe_name = data["recipe"]
        self.ingredients = data["ingredient"]
        self.ingredient_name = data["ingredient"]["ingredientName"]

    def _process_request(self):
        if database_handler.DatabaseHandler.does_recipe_ingredient_exist(self.databaseConnection, self.recipe_name,
                                                                         self.ingredient_name, self.username):
            return RESPONSE_CODES["exists"]

        return RESPONSE_CODES["unauthorized"]

    def format_response(self):
        response_dictionary = {
            "code": f"{self._process_request()}",
            "content": {
                "none": "none",
            },
        }
        return json.dumps(response_dictionary)


class GetRecipesRequest:
    def __init__(self, json_file):
        if json_file is None:
            raise Exception("Must be provided JSON data")
        self.databaseConnection = database_handler.DatabaseHandler().connect_to_database()
        data = json.loads(json_file)
        if data.get("username") is None and data.get("password") is None:
            raise Exception("JSON data does not have required information")
        self.username = data["username"]

    def _process_request(self):
        return database_handler.DatabaseHandler().select_all_recipes_for_user(self.databaseConnection,
                                                                              self.username)

    def format_response(self):
        string = self._process_request()
        response_dictionary = {
            "code": f"{RESPONSE_CODES['success']}",
            "content": string,
        }
        return json.dumps(response_dictionary)


class GetRecipeIngredientsRequest:
    def __init__(self, json_file):
        if json_file is None:
            raise Exception("Must be provided JSON data")
        self.databaseConnection = database_handler.DatabaseHandler().connect_to_database()
        data = json.loads(json_file)
        if data.get("username") is None and data.get("password") is None:
            raise Exception("JSON data does not have required information")
        self.username = data["username"]
        self.recipe = data["recipe"]

    def _process_request(self):
        return database_handler.DatabaseHandler().select_all_ingredients_for_recipe(self.databaseConnection,
                                                                                    self.recipe, self.username)

    def format_response(self):
        response_dictionary = {
            "code": f"{RESPONSE_CODES['success']}",
            "content": self._process_request(),
        }
        return json.dumps(response_dictionary)


class AddRecipeIngredientRequest:
    def __init__(self, json_file):
        if json_file is None:
            raise Exception("Must be provided JSON data")
        self.databaseConnection = database_handler.DatabaseHandler().connect_to_database()
        data = json.loads(json_file)
        if data.get("username") is None and data.get("password") is None:
            raise Exception("JSON data does not have required information")
        self.username = data["username"]
        self.recipe = data["recipe"]
        self.ingredients = data["ingredient"]
        self.ingredient_name = data["ingredient"]["ingredientName"]
        self.ingredient_quantity = data["ingredient"]["quantity"]
        self.ingredient_type = data["ingredient"]["ingredientType"]

    def _process_request(self):
        if database_handler.DatabaseHandler().add_recipe_ingredient(self.databaseConnection, self.recipe,
                                                                    self.ingredient_name,
                                                                    self.ingredient_quantity, self.ingredient_type,
                                                                    self.username):
            return RESPONSE_CODES["success"]
        return RESPONSE_CODES["failure"]

    def format_response(self):
        response_dictionary = {
            "code": f"{self._process_request()}",
            "content": {
                "none": "none",
            },
        }
        return json.dumps(response_dictionary)


class RemoveRecipeIngredientRequest:
    def __init__(self, json_file):
        if json_file is None:
            raise Exception("Must be provided JSON data")
        self.databaseConnection = database_handler.DatabaseHandler().connect_to_database()
        data = json.loads(json_file)
        if data.get("username") is None and data.get("password") is None:
            raise Exception("JSON data does not have required information")
        self.username = data["username"]
        self.recipe = data["recipe"]
        self.ingredients = data["ingredient"]
        self.ingredient_name = data["ingredient"]["ingredientName"]
        self.ingredient_quantity = data["ingredient"]["quantity"]
        self.ingredient_type = data["ingredient"]["ingredientType"]

    def _process_request(self):
        if database_handler.DatabaseHandler().delete_recipe_ingredient(self.databaseConnection,
                                                                       self.recipe,
                                                                       self.ingredient_name,
                                                                       self.ingredient_quantity, self.ingredient_type,
                                                                       self.username):
            return RESPONSE_CODES["success"]
        return RESPONSE_CODES["failure"]

    def format_response(self):
        response_dictionary = {
            "code": f"{self._process_request()}",
            "content": {
                "none": "none",
            },
        }
        return json.dumps(response_dictionary)


class RemoveIngredientRequest:
    def __init__(self, json_file):
        if json_file is None:
            raise Exception("Must be provided JSON data")
        self.databaseConnection = database_handler.DatabaseHandler().connect_to_database()
        data = json.loads(json_file)
        if data.get("username") is None and data.get("password") is None:
            raise Exception("JSON data does not have required information")
        self.username = data["username"]
        self.ingredients = data["ingredient"]
        self.ingredient_name = data["ingredient"]["ingredientName"]
        self.ingredient_quantity = data["ingredient"]["quantity"]
        self.ingredient_type = data["ingredient"]["ingredientType"]

    def _process_request(self):
        if database_handler.DatabaseHandler().delete_ingredient(self.databaseConnection,
                                                                self.username, self.ingredient_name,
                                                                self.ingredient_quantity, self.ingredient_type):
            return RESPONSE_CODES["success"]
        return RESPONSE_CODES["failure"]

    def format_response(self):
        response_dictionary = {
            "code": f"{self._process_request()}",
            "content": {
                "none": "none",
            },
        }
        return json.dumps(response_dictionary)


class AlterRecipeStepRequest:
    def __init__(self, json_file):
        if json_file is None:
            raise Exception("Must be provided JSON data")
        self.databaseConnection = database_handler.DatabaseHandler().connect_to_database()
        data = json.loads(json_file)
        self.username = data["username"]
        self.recipe = data["recipe"]
        self.recipe_steps = data["steps"]

    def _process_request(self):
        if database_handler.DatabaseHandler().alter_recipe_steps(self.databaseConnection,
                                                                 self.username,
                                                                 self.recipe, self.recipe_steps):
            return RESPONSE_CODES["success"]
        return RESPONSE_CODES["failure"]

    def format_response(self):
        response_dictionary = {
            "code": f"{self._process_request()}",
            "content": {
                "none": "none",
            },
        }
        return json.dumps(response_dictionary)


class AddRecipeRequest:
    def __init__(self, json_file):
        if json_file is None:
            raise Exception("Must be provided JSON data")
        self.databaseConnection = database_handler.DatabaseHandler().connect_to_database()
        data = json.loads(json_file)
        self.username = data["username"]
        self.recipe = data["recipe"]
        self.description = data["description"]
        self.time = data["time"]
        self.steps = data["steps"]

    def _process_request(self):
        if database_handler.DatabaseHandler().add_recipe(self.databaseConnection,
                                                         self.username,
                                                         self.recipe, self.description, self.time, self.steps):
            return RESPONSE_CODES["success"]
        return RESPONSE_CODES["failure"]

    def format_response(self):
        response_dictionary = {
            "code": f"{self._process_request()}",
            "content": {
                "none": "none",
            },
        }
        return json.dumps(response_dictionary)


class RemoveRecipeRequest:
    def __init__(self, json_file):
        if json_file is None:
            raise Exception("Must be provided JSON data")
        self.databaseConnection = database_handler.DatabaseHandler().connect_to_database()
        data = json.loads(json_file)
        self.username = data["username"]
        self.recipe = data["recipe"]

    def _process_request(self):
        if database_handler.DatabaseHandler().remove_recipe(self.databaseConnection,
                                                            self.username,
                                                            self.recipe):
            return RESPONSE_CODES["success"]
        return RESPONSE_CODES["failure"]

    def format_response(self):
        response_dictionary = {
            "code": f"{self._process_request()}",
            "content": {
                "none": "none",
            },
        }
        return json.dumps(response_dictionary)
