package com.learning.testCases;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class TC000_GET_RetrieveASingleRecord {

    @Test
    public void getSingleEmployeeData()
    {
        int id=4;
        given()
                .when()
                    .get("https://dummy.restapiexample.com/api/v1/employee/"+id)
                .then()
                    .statusCode(200)
                    .body("status", equalTo("success"))
                    .body("data.id", equalTo(4))
                    .log().all();
    }

}
