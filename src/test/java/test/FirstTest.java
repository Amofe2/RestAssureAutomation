package test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.json.simple.JSONObject;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class FirstTest {
    private String savedToken;
//    @Test
//    public void test1(){
//        Response response = get("https://staging.lemonade.finance/lemonadefinance/v2/country/list");
//
//       System.out.println(response.getStatusCode());
//        System.out.println(response.getTime());
//        System.out.println(response.getBody().asString());
//
//        Assert.assertEquals(response.getStatusCode(),200);
//    }

//    @Test
//    public void test2(){
//
//        baseURI = "https://staging.lemonade.finance/lemonadefinance";
//        given().get("/v2/country/list")
//                .then().statusCode(200)
//                .body("data.ID[0]", equalTo("031ff31d-4f03-4b50-a172-5d58f2df112f"),
//                        "data.card_aggregate_amount_limit[0]", equalTo(0));
//    }

    @Test
    public void testPost(){
        JSONObject request = new JSONObject();

        request.put("phone_number", "+447925791089");
        request.put("password", "Sandbox1!@");

        String authToken = given()
                .baseUri("https://staging.lemonade.finance/lemonadefinance")
                .body(request.toJSONString())
                .when()
                .post("/v4/user/login")
                .then().statusCode(200)
                .extract()
                .path("data.token");
//        System.out.println("extracted Token: " + authToken);
        // Save to a static variable or ITestContext as discussed before
        this.savedToken = authToken;
    }

    @Test(dependsOnMethods = "testPost")
    public void testApplication(){
        JSONObject request = new JSONObject();
        System.out.println(savedToken);
   String state =     given()
                .baseUri("https://credit-staging.lemfi.com/lemonadefinance")
                .header("bVersion", "v24.6.3") // Matches Postman's behavior
                .auth().oauth2(savedToken)
                .contentType("application/json")
                .when()
                .get("/v1/application")
                .then().statusCode(200)
                .extract()
                .path("data.state");

   System.out.println(state);
    }
}
