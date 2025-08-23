package hooks;

import io.cucumber.java.BeforeAll;
import io.restassured.RestAssured;

public class BaseApi {
    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = support.Config.get("baseUrl");
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
}