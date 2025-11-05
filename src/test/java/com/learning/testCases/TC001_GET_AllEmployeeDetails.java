package com.learning.testCases;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class TC001_GET_AllEmployeeDetails {

    @Test
    public void getEmployeeDetails()
    {
        given()
                .when()
                    .get("https://dummy.restapiexample.com/api/v1/employees")
                .then()
                    .statusCode(200)
                    .statusLine("HTTP/1.1 200 OK")
                    .assertThat().body("status" ,equalTo("success"))
                    .header("Content-Type","application/json");
    }
}
