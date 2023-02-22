from threading import Thread

from server.server import runServer


def main():
    server = Thread(target=runServer)
    print("main - starting server")
    server.start()
    print("main - waiting for server to start")


if __name__ == "__main__":
    main()
