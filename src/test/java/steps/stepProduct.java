package steps;

import com.github.javafaker.Faker;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import java.util.*;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class stepProduct {

    private Response response;

    String storedId;
    String gettingId;

    Faker faker = new Faker();

    @Given("send {string} request to {string}")
    public void send_request_to(String method, String path) {


        switch (method){
            case "GET":
                response = given().when().get(path);
                storedId = response.jsonPath().getString("id[0]");
                break;

            case "GET1":
                response = given().when().get(path+storedId);
                break;

            case "POST" :
                //Berfungsi responsePOST array didalam object
                List<String> images = new ArrayList<>();
                images.add(faker.internet().image());

                //Response object
                Map<String, Object> requestBodyMap = new HashMap<>();
                requestBodyMap.put("title", faker.commerce().productName());
                requestBodyMap.put("price", faker.number().numberBetween(100, 200));
                requestBodyMap.put("description", faker.lorem().sentence());
                requestBodyMap.put("categoryId", faker.number().numberBetween(1, 5));
                requestBodyMap.put("images", images);

                response = given().contentType("application/json").body(requestBodyMap).request("POST", path);
                gettingId = response.jsonPath().getString("id");
                break;

            case "PUT" :
                //Berfungsi responsePOST array didalam object
                List<String> imagesPut = new ArrayList<>();
                imagesPut.add(faker.internet().image());

                //Response object
                Map<String, Object> requestBodyMapPut = new HashMap<>();
                requestBodyMapPut.put("title", faker.commerce().productName());
                requestBodyMapPut.put("price", faker.number().numberBetween(100, 200));
                requestBodyMapPut.put("description", faker.lorem().sentence());
                requestBodyMapPut.put("categoryId", faker.number().numberBetween(1, 5));
                requestBodyMapPut.put("images", imagesPut);

                response = given().contentType("application/json").body(requestBodyMapPut).request("PUT", path+gettingId);
                break;

            case "DELETE" :
                response = given().when().delete(path+gettingId);
                break;

            default :
                throw new IllegalArgumentException("Method not supported");
        }
    }

    @When("response status code should be {int}")
    public void response_status_code_should_be(Integer statusCode) {
        response.then().statusCode(statusCode);
    }

    @Then("verification json schema {string}")
    public void verification_json_schema(String jsonFile) {
        response.then().assertThat().body(matchesJsonSchemaInClasspath("schema/"+jsonFile));
    }
}