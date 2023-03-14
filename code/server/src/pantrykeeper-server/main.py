from threading import Thread

from test_json import json_string
from request import request_handler
from server.server import run_server
import pprint


def main():

    server = Thread(target=run_server)
    print("main - starting server")
    server.start()
    print("main - waiting for server to start")

    # rh = request_handler.GetIngredientsRequest(json_string)
    # pprint.pprint(rh.format_response())

if __name__ == "__main__":
    main()
