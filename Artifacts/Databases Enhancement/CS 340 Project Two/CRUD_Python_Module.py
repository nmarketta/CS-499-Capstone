# Example Python Code to Insert a Document 

from pymongo import MongoClient 
from bson.objectid import ObjectId 

class AnimalShelter(object): 
    """ CRUD operations for Animal collection in MongoDB """ 

    def __init__(self, USER, PASS): 
        # Initializing the MongoClient. This helps to access the MongoDB 
        # databases and collections. This is hard-wired to use the aac 
        # database, the animals collection, and the aac user. 
        # 
        # You must edit the password below for your environment. 
        # 
        # Connection Variables 
        # 
        USER = 'aacuser' 
        PASS = 'Carbuncle' 
        HOST = 'localhost' 
        PORT = 27017 
        DB = 'aac' 
        COL = 'animals' 
        # 
        # Initialize Connection 
        # 
        self.client = MongoClient('mongodb://%s:%s@%s:%d' % (USER,PASS,HOST,PORT))
        self.database = self.client['%s' % DB]
        self.collection = self.database['%s' % COL]

    # Create a method to return the next available record number for use in the create method
            
    # Complete this create method to implement the C in CRUD. 
    def create(self, data):
        if not isinstance(data, dict) or not data: 
            raise ValueError("Nothing to save, because data parameter is empty")
            
        try:
            insert = self.database.animals.insert_one(data)  # data should be dictionary 
            if insert.acknowledged:
                return True
        except Exception as e:
            print(f"Database error: {e}")
            return False

    # Create method to implement the R in CRUD.
    def read(self, criteria= None):
        if criteria is not None:
            data = list(self.database.animals.find(criteria, {"_id": False}))   
             
        else:
            data = list(self.database.animals.find({}, {"_id": False}))
            
        return data
    
    # Method to implement the U in CRUD
    def update(self, searchData, updateData):
        if searchData is not None:
            if self.database.animals.count_documents(searchData, limit = 1) != 0:
                update_result = self.database.animals.update_many(searchData, { "$set": updateData })
                result = update_result.modified_count
            else:
                result = "Document not found"
            return result
        else:
            raise Exception("Nothing to update, because data parameter is empty")
            
    # Method to implement the D in CRUD
    def delete(self, deleteData):
        if deleteData is not None:
            if deleteData:
                delete_result = self.database.animals.delete_many(deleteData)
                return delete_result.deleted_count
            else:
                result = "Document not found"
            return result
        else:
            raise Exception("Nothing to delete, because data parameter is empty")
        