package stepdefinitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class hooks {
	
	@Before("@DeletePlace")
	public void beforeScenario() throws IOException
	{
		//execute only when placid is NULL
		
		
		stepDefinitions m = new stepDefinitions();
		
		if(stepDefinitions.place_id==null)
		{
		m.add_place_payload("RJ", "Arab", "Jain Center");
		m.user_calls_using_http_request("AddPlaceAPI", "POST");
		m.verify_place_id_created_maps_to_using("RJ", "getPlaceAPI");
		}
	}

}
