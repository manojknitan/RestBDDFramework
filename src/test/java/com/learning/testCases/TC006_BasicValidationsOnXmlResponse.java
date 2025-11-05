package com.learning.testCases;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class TC006_BasicValidationsOnXmlResponse {


    @Test
    public void contentValidation()
    {
                given()

                .when()
                    .get("https://mocktarget.apigee.net/xml")

                .then()

                    //1. verifying single content in response
                    .body("root.firstName", equalTo("John"))
                    .body("root.state", equalTo("CA"))

                    //2. verifying multiple contents
                    .body("root.text()", equalTo("San JoseJohnDoeCA"))

                    //3. verifying values using xml-path in xml response
                        .body(hasXPath("/root/firstName", containsString("John")))
                        .body(hasXPath("/root/firstName[text()='John']"))
                        .log().all();



    }
}
