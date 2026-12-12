# Example Python Code to Insert a Document 

import os
from dotenv import load_dotenv
from pymongo import MongoClient 
# UPDATE added pymongo specific error handling
from pymongo.errors import DuplicateKeyError, PyMongoError
# UPDATE Loads credentials for database from a .env file that can be accessed using os.getenv()
load_dotenv()


class AnimalShelter(object): 
    """ CRUD operations for Animal collection in MongoDB """ 
    # UPDATE placed DC and COL in constructer for local testing purposes
    def __init__(self, USER=None, PASS=None, DB='aac', COL='animals'): 
        #
        # Connection Variables 
        # 
        # UPDATE Added environment variables to avoid hardcoding credentials into the source code
        # 
        USER = USER or os.getenv("MONGO_USER")
        PASS = PASS or os.getenv("MONGO_PASSWORD")
        HOST = os.getenv("MONGO_HOST", "localhost") 
        PORT = int(os.getenv("MONGO_PORT", "27017"))
        # 
        # Initialize Connection 
        # 
        # UPDATE Bypasses authentication for local testing purposes
        # Authentication should be configured for deployment
        if USER is None or PASS is None:
            self.client = MongoClient(host=HOST, port=PORT, serverSelectionTimeoutMS=5000)
        # UPDATE Checks credentials when they are available, added server selection timeout to avoid indefinite wait
        elif USER and PASS:
            self.client = MongoClient(host=HOST, port=PORT, username=USER, password=PASS, serverSelectionTimeoutMS=5000)
        # UPDATE Added error handling for when credentials are not found
        else:
            raise ValueError("MongoDB credentials are required.")
        # Select specified database and collection to access MongoDB documents used by CRUD methods
        self.database = self.client[DB]
        self.collection = self.database[COL]
        # UPDATE Verifies connection to database
        try:
            self.client.admin.command("ping")
        # If connection check fails, close the client
        except PyMongoError as e: 
            self.client.close()
            raise ConnectionError(f"There was a problem connecting to MongoDB: {e}") from e

    ######################
    # CRUD Functionality #
    ######################

    # Create 
    def create(self, data):
        # Validate input before attempting database insertion
        if not isinstance(data, dict) or not data: 
            raise ValueError("Nothing to save, because data parameter is empty")
            
        try:
            # UPDATE Changed variable name from insert to result to match rest of functions,
            # as well as using self.collection to simplify self.database.animals
            # Insert dictionary as a new document in MongoDB and acknowledge that database accepted it
            result = self.collection.insert_one(data)
            return result.acknowledged

        # UPDATE Added exception handling for a duplicate record being found
        except DuplicateKeyError:
            print("Duplicate record found.")
            return False
        # UPDATE Added PyMongo specific error handling
        except PyMongoError as e:
            print(f"Database error: {e}")
            return False

    # Read
    # UPDATE Added projection parameter for better control over what fields are returned
    def read(self, criteria= None, projection= None):
        # If no search criteria is given, use empty filter to match all documents in the collection
        if criteria is None:
            criteria = {}

        # UPDATE Added validation to check that search criteria is supplied as a dictionary
        if not isinstance(criteria, dict):
            raise ValueError("Search criteria must be a dictionary")
        # UPDATE Used to drop ID number from being returned
        if projection is None:
            projection = {"_id": False}  
        # UPDATE Added validation for projection
        if not isinstance(projection, dict):
            raise ValueError("Projection must be a dictionary.")
        
        try:
            # Execute query using supplied criteria and projection, convert results to a list for display
            results = self.collection.find(criteria, projection)
            return list(results)
        # Handle database error and return an empty list 
        except PyMongoError as e:
            print(f"Database error: {e}")
            return []


     # Update One
     # UPDATE Added function to update a single document
    def update_one(self, searchData, updateData):
        # Validates that search data is given as a dictionary and not empty
        if not isinstance(searchData, dict) or not searchData:
            raise ValueError("Search criteria can not be empty.")
        # Validates that update data is given as a dictionary and not empty
        if not isinstance(updateData, dict) or not updateData:
            raise ValueError("Update data can not be empty.")
        # UPDATE This keeps ID from being modified
        if "_id" in updateData:
            raise ValueError("ID can not be updated.")
        
        try:
            # Apply the update to the first document matching the provided search data and return number of modified documents
            result = self.collection.update_one(searchData, {"$set": updateData})
            return result.modified_count
        # Handle database error and return False
        except PyMongoError as e:
            print(f"Database error: {e}")
            return False
            
    # Update Many
    # UPDATE Changed function name to update_many
    def update_many(self, searchData, updateData):
        # Validates that search data is given as a dictionary and not empty
        if not isinstance(searchData, dict) or not searchData:
            raise ValueError("Search criteria must be a dictionary and not empty.")
        # Validates that update data is given as a dictionary and not empty
        if not isinstance(updateData, dict) or not updateData:
            raise ValueError("Update criteria must be a dictionary and not empty.")
        # UPDATE This keeps ID from being modified
        if "_id" in updateData:
            raise ValueError("ID can not be updated.")

        try:
            # Apply the update to every document that matches the provided search data and return the number of modified documents
            result = self.collection.update_many(searchData, {"$set": updateData})
            return result.modified_count
        # Handle database error and return False
        except PyMongoError as e:
            print(f"Database error: {e}")
            return False

    # Delete One
    # UPDATE Added function to delete a single document
    def delete_one(self, deleteData):
        # Validates that the data to be deleted is a dictionary and not empty
        if not isinstance(deleteData, dict) or not deleteData:
            raise ValueError("Delete criteria can not be empty.")
        
        try:
            # Delete the first document that matches the provided data and return the number of deleted documents
            result = self.collection.delete_one(deleteData)
            return result.deleted_count
        # Handle database error and return False
        except PyMongoError as e:
            print(f"Database error: {e}") 
            return False
            
    # Delete Many
    # UPDATE Changed function name to delete_many
    def delete_many(self, deleteData):
        # Validates that the data to be deleted is a dictionary and not empty
        if not isinstance(deleteData, dict) or not deleteData:
            raise ValueError("Deletion criteria must be a dictionary and not empty.")
        
        try:
            # Delete every document that matches the provided data and return the number of deleted documents
            result = self.collection.delete_many(deleteData)
            return result.deleted_count
        # Handle database error and return False
        except PyMongoError as e:
            print(f"Database error: {e}")
            return False

    # Close and End Connection
    # UPDATE Added clean exit 
    def close(self):
        # Close MongoDB connection and release associate resources
        self.client.close()
        