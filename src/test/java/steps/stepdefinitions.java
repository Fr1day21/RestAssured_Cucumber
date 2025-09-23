package steps;

import com.github.javafaker.Faker;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

import java.util.*;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class stepdefinitions {

    private Response response;

    String storedId;
    String gettingId;
    String gettingToken;

    Faker faker = new Faker();

    @Given("send {string} request to {string}")
    public void send_request_to(String method, String path) {


        switch (method){
            case "GET" :
                response = given().when().get(path);
                storedId = response.jsonPath().getString("id[0]");
                break;

            case "GET1" :
                response = given().when().get(path+storedId);
                break;

            case "GET2" :
                response = given().when().get(path);
                break;

            case "GET3" :
                response = given().header("Authorization", "Bearer " + gettingToken).get(path);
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

    @Given("send {string} request to {string} with payload")
    public void sendRequestToWithPayload(String method, String path, DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);

        for (Map<String, String> row : rows) {
            Map<String, Object> payload = new HashMap<>();

            for (Map.Entry<String, String> entry : row.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();

                switch (value){
                    case "randomTitle" :
                        payload.put(key, faker.commerce().productName());
                        break;

                    case "randomPrice" :
                        payload.put(key, faker.number().numberBetween(100, 200));
                        break;

                    case "randomDesc" :
                        payload.put(key, faker.lorem().sentence());
                        break;

                    case "randomCategory" :
                        payload.put(key, faker.number().numberBetween(11, 15));
                        break;

                    case "randomImages" :
                        payload.put(key, Collections.singletonList(faker.internet().image()));
                        break;

                    case "updateProduct" :
                        payload.put(key, faker.cat().name());
                        break;

                    case "randomNameCategory" :
                        payload.put(key, faker.commerce().material());
                        break;

                    case "randomImage" :
                        payload.put(key, faker.internet().image());
                        break;

                    case "randomName" :
                        payload.put(key, faker.harryPotter().character());
                        break;

                    case "randomEmail" :
                        payload.put(key, faker.internet().emailAddress());
                        break;

                    case "randomPassword" :
                        payload.put(key, faker.internet().password());
                        break;

                    default:
                        payload.put(key, value);
                }
            }
            switch (method){
                case "POST" :
                    response = given().contentType("application/json").body(payload).request("POST", path);
                    gettingId = response.jsonPath().getString("id");
                    break;

                case "POST1" :
                    response = given().contentType("application/json").body(payload).request("POST", path);
                    gettingToken = response.jsonPath().getString("access_token");
                    break;

                case "PUT" :
                    response = given().contentType("application/json").body(payload).request("PUT", path+gettingId);
                    break;

                default:
                    throw new IllegalArgumentException("Method not supported");
            }
        }
    }
}