package com.learning.testCases;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItems;

/*
*
1) Test Status Code
2) Logging Response
3) Verifying Single content in Response body
4) Verifying Multiple contents in Response body
5) Setting Parameters & Headers
* */
public class TC005_BasicValidationsOnJSONResponse {

    @Test(priority=1)
    public void statusCodeValidation()
    {
                given()
                .when()
                    .get("https://dummy.restapiexample.com/api/v1/employee/1")
                .then()
                    .statusCode(200);
                    //.log().all();

    }

    @Ignore
    @Test(priority = 2)
    public void logResponseValidation()
    {
                given()
                .when()
                    .get("https://restcountries.com/v3.1/name/india")
                .then()
                    .statusCode(200)
                        .log().all();

    }

    @Test
    public void singleContentValidation()
    {
                given()
                .when()
                    .get("https://dummy.restapiexample.com/api/v1/employees")
                .then()
                    .statusCode(200)
                    .body("data[0].employee_name", equalTo("Tiger Nixon"))
                    .body("data[0].employee_name", hasItems("Tiger Nixon","Garrett Winters","Ashton Cox"))
                    .log().all();

    }

    @Test(priority = 3)
    public void paramsAndHeadersValidation()
    {
                given()
                        .param("myname", "manoj")
                        .header("myheader", "indian")
                .when()
                        .get("https://dummy.restapiexample.com/api/v1/employees")
                .then()
                        .statusCode(200)
                        .log().all();
    }
}
