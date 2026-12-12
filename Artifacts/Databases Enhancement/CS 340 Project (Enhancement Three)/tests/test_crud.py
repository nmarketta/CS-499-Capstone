# UPDATE Created a test file to make sure CRUD functionality works as expected
import pytest
from CRUD_Python_Module import AnimalShelter
# Creates a temporary test database that is removed after each test
@pytest.fixture
def shelter():
    db = AnimalShelter(DB="aac_test")

    yield db

    db.client.drop_database("aac_test")
    db.close()

# Sample animal record for testing
@pytest.fixture
def animal_data():
    return {
        "animal_type": "Dog",
        "name": "Bruce",
        "breed": "Doberman",
        "age_upon_outcome": "5 years",
        "sex_upon_outcome": "Neutered Male"
    }

################
# Create Tests #
################

# Tests that the Create method inserts a record successfully
def test_create(shelter, animal_data):
    result = shelter.create(animal_data)
    # Check to see that insertion was successful
    assert result is True
    # Check to see that the record exists
    records = shelter.read({"name": "Bruce"})
    assert len(records) == 1
    assert records[0]["breed"] == "Doberman"

# Test that an empty record cannot be inserted
def test_create_empty(shelter):
    with pytest.raises(ValueError):
        shelter.create({})

# Test that an invalid entry is not inserted
def test_create_invalid_data(shelter):
    with pytest.raises(ValueError):
        shelter.create("Invalid")

################
#  Read Tests  #
################

# Tests that the Read method can retieve all records in the collection
def test_read(shelter, animal_data):
    shelter.create(animal_data)

    animal_2 = {
        "name": "Ollie",
        "animal_type": "Cat",
        "breed": "Domestic Shorthair"
    }

    shelter.create(animal_2)
    # Read all records in collection and store in variable
    records = shelter.read({})
    # Assert that there are exactly two records
    assert len(records) == 2

# Test to make sure you can search for a specific criteria
def test_read_criteria(shelter, animal_data):
    shelter.create(animal_data)
    # Read specified search result and store in variable
    records = shelter.read({"name": "Bruce"})
    # Assert that one record was found and that it matches what was expected
    assert len(records) == 1
    assert records[0]["name"] == "Bruce"
    assert records[0]["animal_type"] == "Dog"

# Test to check that read picks up nothing when there is no match
def test_read_no_match(shelter):
    records = shelter.read({"name": "Bruce"})
    # Assert that records are empty
    assert records == []

# Test to make sure that an error is handled when criteria is invalid
def test_read_invalid_criteria(shelter):
    with pytest.raises(ValueError):
        shelter.read("Bruce")

# Test to make sure that an error is thrown when projection is invalid
def test_read_invalid_projection(shelter):
    with pytest.raises(ValueError):
        shelter.read({}, "Invalid")

# Test to make sure that a duplicate record has been found
def test_duplicate_key(shelter, animal_data):
    #Insert record and verify creation
    result = shelter.create(animal_data)
    assert result is True

    # Create duplicate record and attempt to insert
    duplicate = animal_data.copy()
    result = shelter.create(duplicate)
    # Check to see that it was rejected because of duplicate ID
    assert result is False

######################
#  Update One Tests  #
######################

# Tests that the Update One method works properly
def test_update_one(shelter, animal_data):
    shelter.create(animal_data)
    # Update breed in record
    result = shelter.update_one(
        {"name": "Bruce"},
        {"breed": "German Shepherd"}
    )
    # Assert that only 1 record was updated and that the breed matches the update
    assert result == 1
    records = shelter.read({"name": "Bruce"})
    assert records[0]["breed"] == "German Shepherd"

# Test to make sure nothing is updated when there is no match
def test_update_one_no_match(shelter):
    result = shelter.update_one(
        {"name": "Bruce"},
        {"breed": "German Shepherd"}
    )
    # Assert that nothing was updated
    assert result == 0

# Test to make sure that an error is handled when search is invalid
def test_update_one_invalid_search(shelter, animal_data):
    shelter.create(animal_data)

    with pytest.raises(ValueError):
        shelter.update_one({}, {"breed": "Doberman"})

# Test to make sure that an error is handled when data is invalid
def test_update_one_invalid_data(shelter, animal_data):
    shelter.create(animal_data)
    
    with pytest.raises(ValueError):
        shelter.update_one({"name": "Bruce"}, {})

# Test to make sure that attempting to update an id fails and handles the error
def test_update_one_id_not_allowed(shelter, animal_data):
    shelter.create(animal_data)

    with pytest.raises(ValueError):
        shelter.update_one({"name": "Bruce"}, {"_id": "12"})

#######################
#  Update Many Tests  #
#######################

# Tests that the Update Many method works properly
def test_update_many(shelter):
    shelter.create({
        "name": "Bruce", 
        "animal_type": "Dog",
        "breed": "Doberman"
    })

    shelter.create({
        "name": "Dolly", 
        "animal_type": "Dog",
        "breed": "Doberman"
    })
    # Update all records where breed is Doberman
    result = shelter.update_many({"breed": "Doberman"}, {"breed": "German Shepherd"})
    # Assert that both records were updated and that they match the new entry
    assert result == 2
    records = shelter.read({"breed": "German Shepherd"})
    assert len(records) == 2

# Test to make sure that nothing is updated when there is no match
def test_update_many_no_match(shelter):
    result = shelter.update_many(
        {"name": "Bruce"},
        {"breed": "German Shepherd"}
    )
    # Assert that nothing was updated
    assert result == 0

# Test to make sure that an error is handled when search is invalid
def test_update_many_invalid_search(shelter, animal_data):
    shelter.create(animal_data)
    
    with pytest.raises(ValueError):
        shelter.update_many({}, {"breed": "Doberman"})

# Test to make sure that an error is handled when data is invalid
def test_update_many_invalid_data(shelter, animal_data):
    shelter.create(animal_data)
        
    with pytest.raises(ValueError):
        shelter.update_many({"name": "Bruce"}, {})

# Test to make sure that attempting to update an id fails and handles the error
def test_update_many_id_not_allowed(shelter, animal_data):
    shelter.create(animal_data)
    
    with pytest.raises(ValueError):
        shelter.update_many({"name": "Bruce"}, {"_id": "12"})

######################
#  Delete One Tests  #
######################

# Tests that Delete One method removes a matching document
def test_delete_one(shelter, animal_data):
    shelter.create(animal_data)
    # Delete record
    result = shelter.delete_one({"name": "Bruce"})
    # Assert that the delete count is 1 and that the record no longer exists
    assert result == 1
    records = shelter.read({"name": "Bruce"})
    assert len(records) == 0

# Tests to make sure that nothing is deleted when there is no match
def test_delete_one_no_match(shelter):
    result = shelter.delete_one({"name": "Bruce"})
    # Assert that nothing was deleted
    assert result == 0

# Tests to make sure that an error is handled when criteria is invalid
def test_delete_one_invalid_criteria(shelter, animal_data):
    shelter.create(animal_data)

    with pytest.raises(ValueError):
        shelter.delete_one({})

# Tests to make sure that an error is handled when type is invalid
def test_delete_one_invalid_type(shelter, animal_data):
    shelter.create(animal_data)
    
    with pytest.raises(ValueError):
        shelter.delete_one("Bruce")

#######################
#  Delete Many Tests  #
#######################

# Tests that the Delete Many method removes all matching documents
def test_delete_many(shelter):
    shelter.create({
        "name": "Bruce", 
        "animal_type": "Dog",
        "breed": "Doberman"
    })
    
    shelter.create({
        "name": "Dolly", 
        "animal_type": "Dog",
        "breed": "Doberman"
    })
    
    shelter.create({
        "name": "Ollie",
        "animal_type": "Cat",
        "breed": "Domestic Shorthair"
    })
    # Delete all records where animal_type is Cat
    result = shelter.delete_many({"animal_type": "Cat"})
    # Assert that delete count is 1 and that the other two records still exist
    assert result == 1
    remaining = shelter.read({})
    assert len(remaining) == 2

# Tests to make sure that no records are deleted when there is no match
def test_delete_many_no_match(shelter):
    result = shelter.delete_many({"name": "Bruce"})
    # Assert that no records were deleted
    assert result == 0

# Tests to make sure that an error is handled when criteria is invalid
def test_delete_many_invalid_criteria(shelter, animal_data):
    shelter.create(animal_data)

    with pytest.raises(ValueError):
        shelter.delete_many({})

# Tests to make sure that an error is handled when type is invalid
def test_delete_many_invalid_type(shelter, animal_data):
    shelter.create(animal_data)
    
    with pytest.raises(ValueError):
        shelter.delete_many("Dog")
        