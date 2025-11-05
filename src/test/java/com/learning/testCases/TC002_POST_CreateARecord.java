package com.learning.testCases;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class TC002_POST_CreateARecord {

    public static HashMap hm = new HashMap();

    @BeforeClass
    public void getData()
    {
        //"name":"test","salary":"123","age":"23"
        hm.put("name", "test");
        hm.put("salary", "123");
        hm.put("age", "23");

        RestAssured.baseURI = "https://dummy.restapiexample.com/api/v1";
        RestAssured.basePath = "/create";
    }

    @Test
    public void createEmployee()
    {
        given()
                .contentType("application/json")
                .body(hm)
                .when()
                    .post()
                .then()
                    .statusCode(200)
                    .and()
                    .assertThat().body("status", equalTo("success"));

    }
}
