package hooks;

import io.cucumber.java.Before;
import io.restassured.RestAssured;


public class Hooks {

    String Base_URL = "https://api.escuelajs.co";

    @Before
    public void setUp(){
        RestAssured.baseURI = Base_URL;
    }

}
