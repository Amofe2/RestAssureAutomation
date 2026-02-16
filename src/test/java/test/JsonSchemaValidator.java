package test;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;

public class JsonSchemaValidator {
    @Test
    public void testThisNow(){

        baseURI = "https://staging.lemonade.finance/lemonadefinance";
        given().get("/v2/country/list")
                .then().assertThat()
                .body(matchesJsonSchemaInClasspath("test/schema.json"))
                .statusCode(200)
                .body("data.ID[0]", equalTo("031ff31d-4f03-4b50-a172-5d58f2df112f"),
                        "data.card_aggregate_amount_limit[0]", equalTo(0));
    }
}
