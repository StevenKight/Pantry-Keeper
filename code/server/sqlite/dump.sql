PRAGMA foreign_keys=OFF;
BEGIN TRANSACTION;

CREATE TABLE Users (
    username VARCHAR(20) Primary Key,    
    userPassword VARCHAR(20) NOT NULL
);

INSERT INTO Users VALUES('Gavin','password');
INSERT INTO Users VALUES('Ron','Swanson');
INSERT INTO Users VALUES('t','t');
INSERT INTO Users VALUES('Tom','Tom');
INSERT INTO Users VALUES('testuser','asdfgH23');

CREATE TABLE Ingredients (
    ID INTEGER PRIMARY KEY AUTOINCREMENT,    
    ingredientName VARCHAR(30),    
    quantity INT,    
    ingredientType VARCHAR(20),    
    username VARCHAR(20),
    recipename VARCHAR(20),
    FOREIGN KEY(username) REFERENCES Users(username)
    FOREIGN KEY(recipename) REFERENCES Recipes(recipename)
);
    
CREATE TABLE Recipes (    
    recipename VARCHAR(20),
    username VARCHAR(20),
    recipeDescription VARCHAR(500),
    recipeTotalTime VARCHAR(5),
    recipeSteps VARCHAR(1000),
    PRIMARY KEY (recipename, username),
    FOREIGN KEY(username) REFERENCES Users(username)
);
    
DELETE FROM sqlite_sequence;
COMMIT;