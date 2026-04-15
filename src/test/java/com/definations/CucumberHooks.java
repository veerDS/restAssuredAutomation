package com.definations;



import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;




public class CucumberHooks {
	public static String browserName;
	private static boolean dunit = false;
	public static Response response;
	public static ValidatableResponse validateResponse;
	static Scenario scenario;
	
	
	
	@Before
	public void beforeEveryScenario(Scenario sc) {
		scenario = sc;
		System.out.println("scenarioname "+sc.getName());
		RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
		System.out.println("runs before background in every scenario and dunit value is "+dunit);
	}

	@Before
	   public void beforeAll() {
	       if(!dunit) {
	           Runtime.getRuntime().addShutdownHook(afterAllThread);
	           System.out.println("Will be executed when dunit is false and changing dunit to true");
	           dunit = true;
	       }
	   }
	
	Thread afterAllThread = new Thread() {
        public void run() {
            System.out.println("snake!"+" dunit value is: "+dunit);
            
            
        }
    };
	
	@After
	public void executeAtEndOfScenario(Scenario sc) {
		System.out.println("status is "+sc.getStatus());
		
	}
}




