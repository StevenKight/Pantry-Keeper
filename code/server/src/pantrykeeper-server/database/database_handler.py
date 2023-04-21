import sqlite3
from sqlite3 import Error
import os
import json

DATABASE_CONNECTION = os.path.abspath(
    os.path.join(os.path.dirname(__file__), '../../../..', 'server/sqlite/')) + "/PantryKeeper.db"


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
                """SELECT ingredientName, quantity, ingredientType FROM Ingredients WHERE username = (?) AND recipename IS NULL""",
                (username,)).fetchall()
            conn.commit()
            conn.close()

            return [dict(ix) for ix in rows]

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

            return [dict(ix) for ix in rows]

        except Error as e:
            print(e)

    @staticmethod
    def select_all_ingredients_for_recipe(conn, recipe, username):
        try:
            sql = """SELECT ingredientName, quantity, ingredientType FROM Ingredients WHERE recipename = (?) AND username = (?)"""
            conn.row_factory = sqlite3.Row
            db = conn.cursor()
            rows = db.execute(
                """SELECT ingredientName, quantity, ingredientType FROM Ingredients WHERE recipename = (?) AND username = (?)""",
                (recipe,username)).fetchall()
            conn.commit()
            conn.close()

            return [dict(ix) for ix in rows]

        except Error as e:
            print(e)

    @staticmethod
    def add_recipe_ingredient(conn, recipe, ingredient_name, quantity, ingredient_type, username):
        try:
            sql = """INSERT INTO Ingredients(ingredientName, quantity, ingredientType, recipename, username) VALUES (?,?,?,?,?)"""
            cur = conn.cursor()
            cur.execute(sql, (ingredient_name, quantity, ingredient_type, recipe, username))
            conn.commit()
            conn.close()
            return True

        except Error as e:
            print(e)
            return False

    @staticmethod
    def delete_recipe_ingredient(conn, recipe, ingredient_name, quantity, ingredient_type, username):
        try:
            sql = """DELETE FROM Ingredients WHERE ingredientName = (?) AND quantity = (?) AND ingredientType = (?) AND recipename = (?) AND username = (?)"""
            cur = conn.cursor()
            cur.execute(sql, (ingredient_name, quantity, ingredient_type, recipe, username))
            conn.commit()
            conn.close()
            return True

        except Error as e:
            print(e)
            return False

    @staticmethod
    def alter_recipe_steps(conn, username, recipe, recipe_steps):
        try:
            sql = """UPDATE recipes set recipesteps = (?) where recipename = (?) and username = (?);"""
            cur = conn.cursor()
            cur.execute(sql, (recipe_steps, recipe, username))
            conn.commit()
            conn.close()
            return True

        except Error as e:
            print(e)
            return False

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

    @staticmethod
    def does_ingredient_exist(conn, username, ingredient_name):
        try:
            db = conn.cursor()
            rows = db.execute("""SELECT * FROM Ingredients WHERE username = (?) AND ingredientName = (?) AND recipename IS NULL""",
                              (username, ingredient_name)).fetchall()
            if len(rows) == 0:
                return False
            return True

        except Error as e:
            print(e)

    @staticmethod
    def does_recipe_ingredient_exist(conn, recipe_name, ingredient_name, username):
        try:
            db = conn.cursor()
            rows = db.execute("""SELECT * FROM Ingredients WHERE recipename = (?) AND ingredientName = (?) AND username = (?)""",
                              (recipe_name, ingredient_name, username)).fetchall()
            if len(rows) == 0:
                return False
            return True

        except Error as e:
            print(e)

    @staticmethod
    def add_ingredient(conn, username, ingredient_name, quantity, ingredient_type):
        try:
            sql = """INSERT INTO Ingredients(ingredientName, quantity, ingredientType, username) VALUES (?,?,?,?)"""
            cur = conn.cursor()
            cur.execute(sql, (ingredient_name, quantity, ingredient_type, username))
            conn.commit()
            conn.close()
            return True

        except Error as e:
            print(e)
            return False

    @staticmethod
    def delete_ingredient(conn, username, ingredient_name, quantity, ingredient_type):
        try:
            sql = """DELETE FROM Ingredients WHERE ingredientName = (?) AND quantity = (?) AND ingredientType = (?) AND username = (?) AND recipename is null"""
            cur = conn.cursor()
            cur.execute(sql, (ingredient_name, quantity, ingredient_type, username,))
            conn.commit()
            conn.close()
            return True

        except Error as e:
            print(e)
            return False

    @staticmethod
    def add_recipe(conn, username, recipe, description, time, steps):
        try:
            s = """INSERT INTO Recipes(recipename, username, recipeDescription, recipeTotalTime, recipeSteps) VALUES (?,?,?,?,?)"""
            cur = conn.cursor()
            cur.execute(s, (recipe, username, description, time, steps))
            conn.commit()
            conn.close()
            return True

        except Error as e:
            print(e)
            return False

    @staticmethod
    def remove_recipe(conn, username, recipe):
        try:
            s = """DELETE FROM Recipes WHERE recipename = (?) AND username = (?)"""
            cur = conn.cursor()
            cur.execute(s, (recipe, username,))
            conn.commit()

            sql = """DELETE FROM Ingredients WHERE recipename = (?)"""
            cur = conn.cursor()
            cur.execute(sql, (recipe,))
            conn.commit()
            conn.close()
            return True

        except Error as e:
            print(e)
            return False
