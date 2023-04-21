import json
import zmq

from request import request_handler


def run_server():
    context = zmq.Context()
    socket = context.socket(zmq.REP)
    socket.bind("tcp://127.0.0.1:5555")

    while True:
        #  Wait for next request from client
        print("waiting for message...")
        json_message = socket.recv_string()
        message = json.loads(json_message)
        # Gets message. Gets type. Depending on type, handles data correctly.
        # Sends proper content and/or code for data
        if message["type"] == "authorize":
            print("Processing Authentication")
            auth = request_handler.AuthorizeRequest(json_message)
            socket.send_string(auth.format_response())
            print("------------------------")
        if message["type"] == "checkuser":
            print("Checking for user")
            req = request_handler.CheckUserRequest(json_message)
            socket.send_string(req.format_response())
            print("------------------------")
        if message["type"] == "createuser":
            print("Adding user")
            req = request_handler.AddUserRequest(json_message)
            socket.send_string(req.format_response())
            print("------------------------")
        if message["type"] == "getingredients":
            print("Getting ingredients")
            ingredients = request_handler.GetIngredientsRequest(json_message)
            socket.send_string(ingredients.format_response())
            print("------------------------")
        if message["type"] == "addingredient":
            print("Adding ingredient")
            ingredient = request_handler.AddIngredientRequest(json_message)
            socket.send_string(ingredient.format_response())
            print("------------------------")
        if message["type"] == "checkingredient":
            print("Checking for ingredient")
            ingredient = request_handler.CheckIngredientRequest(json_message)
            socket.send_string(ingredient.format_response())
            print("------------------------")
        if message["type"] == "checkrecipeingredient":
            print("Checking for ingredient")
            ingredient = request_handler.CheckRecipeIngredientRequest(json_message)
            socket.send_string(ingredient.format_response())
            print("------------------------")
        if message["type"] == "getrecipes":
            print("Getting recipes")
            recipe = request_handler.GetRecipesRequest(json_message)
            socket.send_string(recipe.format_response())
            print("------------------------")
        if message["type"] == "getrecipeingredients":
            print("Getting recipe ingredients")
            recipe = request_handler.GetRecipeIngredientsRequest(json_message)
            socket.send_string(recipe.format_response())
            print("------------------------")
        if message["type"] == "addrecipeingredient":
            print("Adding recipe ingredients")
            recipe = request_handler.AddRecipeIngredientRequest(json_message)
            socket.send_string(recipe.format_response())
            print("------------------------")
        if message["type"] == "removerecipeingredient":
            print("Removing recipe ingredient")
            recipe = request_handler.RemoveRecipeIngredientRequest(json_message)
            socket.send_string(recipe.format_response())
            print("------------------------")
        if message["type"] == "removeuseringredient":
            print("Removing user ingredient")
            recipe = request_handler.RemoveIngredientRequest(json_message)
            socket.send_string(recipe.format_response())
            print("------------------------")
        if message["type"] == "alterrecipestep":
            print("Removing user ingredient")
            recipe = request_handler.AlterRecipeStepRequest(json_message)
            socket.send_string(recipe.format_response())
            print("------------------------")
        if message["type"] == "addrecipe":
            print("Adding recipe")
            recipe = request_handler.AddRecipeRequest(json_message)
            socket.send_string(recipe.format_response())
            print("------------------------")
        if message["type"] == "removerecipe":
            print("Removing recipe")
            recipe = request_handler.RemoveRecipeRequest(json_message)
            socket.send_string(recipe.format_response())
            print("------------------------")


if __name__ == "__main__":
    run_server()
