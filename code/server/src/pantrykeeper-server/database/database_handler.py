import sqlite3
from sqlite3 import Error
import os
import json

DATABASE_CONNECTION = os.path.abspath(
    os.path.join(os.path.dirname(__file__), '../../../..', 'server/sqlite/')) + "/PantryKeeper.db"
SELECT_ALL_USERS = "SELECT * FROM Users"
SELECT_SPECIFIC_USER = "SELECT Username FROM Users WHERE Username = ?"
SELECT_SPECIFIC_GROUP_COLLECTIBLES = "SELECT ID FROM UserGroups WHERE groupName = ? AND Username = ?"
INSERT_USER = "INSERT INTO Users(username, userPassword) VALUES (?, ?)"


class DatabaseHandler:

    @staticmethod
    def connect_to_database():
        try:
            return sqlite3.connect(DATABASE_CONNECTION)
        except sqlite3.Error as e:
            print(e)

    @staticmethod
    def is_user_authorized(conn, user, password) -> bool:
        try:
            conn.row_factory = sqlite3.Row
            db = conn.cursor()
            rows = db.execute("""SELECT * FROM Users""").fetchall()
            for creds in rows:
                if creds["username"] == user and creds["userPassword"] == password:
                    return True
            return False

        except Error as e:
            print(e)

    @staticmethod
    def does_user_exist(conn, username) -> bool:
        try:
            conn.row_factory = sqlite3.Row
            db = conn.cursor()
            rows = db.execute("""SELECT * FROM Users where username = (?)""", (username,)).fetchall()

            if len(rows) == 0:
                return False
            return True

        except Error as e:
            print(e)

    @staticmethod
    def select_all_users(conn, json_str=False):
        try:
            conn.row_factory = sqlite3.Row
            db = conn.cursor()
            rows = db.execute("""SELECT * FROM Users""").fetchall()

            if json_str:
                return json.dumps([dict(ix) for ix in rows])
            return rows

        except Error as e:
            print(e)

    @staticmethod
    def select_all_ingredients_for_user(conn, username):
        try:
            conn.row_factory = sqlite3.Row
            db = conn.cursor()
            rows = db.execute(
                """SELECT ingredientName, quantity, ingredientType FROM Ingredients WHERE username = (?)""",
                (username,)).fetchall()
            conn.commit()
            conn.close()

            return json.dumps([dict(ix) for ix in rows])

        except Error as e:
            print(e)

    @staticmethod
    def select_all_recipes_for_user(conn, username, json_str=False):
        try:
            conn.row_factory = sqlite3.Row
            db = conn.cursor()
            rows = db.execute("""SELECT * FROM Recipes where username = (?)""", (username,)).fetchall()
            conn.commit()
            conn.close()

            if json_str:
                return json.dumps([dict(ix) for ix in rows])
            return rows
        except Error as e:
            print(e)

    @staticmethod
    def add_user(conn, user, password):
        try:
            sql = """INSERT INTO Users(username, userPassword) VALUES (?, ?)"""
            cur = conn.cursor()
            cur.execute(sql, (user, password))
            conn.commit()
            conn.close()
            return True

        except Error as e:
            print(e)
            return False
