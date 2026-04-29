Feature: Validating place APIs

@AddPlace
Scenario Outline: Verify if place is being successfully added using AddPlaceAPI

Given  Add place payload "<name>" "<language>" "<address>"
When   user calls "AddPlaceAPI" using "POST" http request
Then   the api call is success with status code 200
And    "status" in response body is "OK"
And    "scope" in response is "APP"
And    Verify place_id created maps to "<name>" using "getPlaceAPI"


 Examples:

			| name 	      | language   | address        |
			| ruby house  | Spanish    | Western Lands  |
#			| Johnson Roy | Chinese    | Domestic Center|

@DeletePlace
Scenario: Verify if DeletePlace functionality is working 

Given DeletePlace payload 
When  user calls "deletePlaceAPI" using "POST" http request
Then   the api call is success with status code 200
And    "status" in response body is "OK"


