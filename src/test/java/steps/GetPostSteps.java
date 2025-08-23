package steps;

import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetPostSteps {
    private Response response;

    @When("I request post {int}")
    public void i_request_post(int id) {
        response = given()
                .when()
                .get("/posts/" + id)
                .then()
                .extract()
                .response();
    }

    @Then("the response status is {int}")
    public void the_response_status_is(int expected) {
        Assertions.assertEquals(expected, response.statusCode());
    }

    @And("the field {string} equals {int}")
    public void the_field_equals(String field, int value) {
        response.then().body(field, equalTo(value));
    }

    @And("the field {string} is not null")
    public void the_field_is_not_null(String field) {
        response.then().body(field, notNullValue());
    }
}