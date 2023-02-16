import time
import os
import sqlite3
import database_handler
# from client_server_samples.client import runClient
# from client_server_samples.server import runServer
from threading import Thread


def main():
    dbH = database_handler.DatabaseHandler()
    conn = database_handler.DatabaseHandler().connect_to_database()
    ROOT_DIR = os.path.abspath(os.path.join(os.path.dirname( __file__ ), '../../..', 'server/sqlite/'))
    db = ROOT_DIR + "/PantryKeeper.db"

    print(dbH.select_all_users(conn, json_str=True))

    # server = Thread(target=runServer)
    # client = Thread(target=runClient)
    # print("main - starting server")
    # server.start()
    # print("main - waiting for server to start")
    # time.sleep(1)
    # print("main - starting client")
    # client.start()
    #
    # while(server.is_alive() or client.is_alive()):
    #     time.sleep(1)
    #
    return
    
    
if(__name__ == "__main__"):
    main()