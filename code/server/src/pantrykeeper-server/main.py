import time
import os
import sqlite3
import mypy
import json
import database_handler
from threading import Thread

import request_handler
from server import runServer


def main():
    # dbH = database_handler.DatabaseHandler()
    # conn = database_handler.DatabaseHandler().connect_to_database()
    # # print(dbH.select_all_users(conn, json_str=True))
    # # print(dbH.does_user_exist(conn, "Gavin"))
    # sample = {
    #     "username": "Gavin",
    #     "password": "Coppola",
    # }
    # sampleJSON = json.dumps(sample)
    # AR = request_handler.AuthorizeRequest(sampleJSON)
    # print(AR.format_response())

    server = Thread(target=runServer)
    # client = Thread(target=runClient)
    print("main - starting server")
    server.start()
    print("main - waiting for server to start")
    time.sleep(1)
    # print("main - starting client")
    # client.start()

    while server.is_alive():
        time.sleep(1)

    return


if __name__ == "__main__":
    main()
