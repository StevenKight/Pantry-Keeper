import sqlite3
import os

DATABASE_CONNECTION = os.path.abspath(os.path.join(os.path.dirname( __file__ ), '../../..', 'server/sqlite/')) + "/PantryKeeper.db"
SELECT_ALL_USERS = "SELECT * FROM Users";
SELECT_SPECIFIC_USER = "SELECT Username FROM Users WHERE Username = ?"
SELECT_SPECIFIC_GROUP_COLLECTIBLES = "SELECT ID FROM UserGroups WHERE groupName = ? AND Username = ?"
INSERT_USER = "INSERT INTO Users(username, userPassword) VALUES (?, ?)"

class DatabaseHandler():

    def connect_to_database(self):
        try:
            sqlite3.connect(DATABASE_CONNECTION)
        except sqlite3.Error as e:
            print(e)

    # def select_all(self,type):

