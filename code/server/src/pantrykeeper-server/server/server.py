import json
import zmq

<<<<<<< HEAD

=======
>>>>>>> main
from request import request_handler


def runServer():
    context = zmq.Context()
    socket = context.socket(zmq.REP)
    socket.bind("tcp://127.0.0.1:5555")

    while True:
        #  Wait for next request from client
        print("waiting for message...")
        json_message = socket.recv_string()
        message = json.loads(json_message)
        print(json_message)
        # Gets message. Gets type. Depending on type, handles data correctly.
        # Sends proper content and/or code for data
        if message["type"] == "authorize":
            print("Processing Authentication")
            auth = request_handler.AuthorizeRequest(json_message)
            socket.send_string(auth.format_response())
            print("Sent auth code")
        if message["type"] == "checkuser":
            print("Checking for user")
            req = request_handler.CheckUserRequest(json_message)
            socket.send_string(req.format_response())
            print("Sent checkUser code")
        if message["type"] == "createuser":
            print("Adding user")
            req = request_handler.AddUserRequest(json_message)
            socket.send_string(req.format_response())
        # if message["type"] == "getIngredients":
        #     ingredients = request_handler.IngredientsRequest(message)
        #     socket.send_string(ingredients.format_response)


if __name__ == "__main__":
    runServer()
