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
    server = Thread(target=runServer)
    
    print("main - starting server")
    server.start()
    print("main - waiting for server to start")


if __name__ == "__main__":
    main()
