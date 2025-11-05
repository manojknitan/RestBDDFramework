package com.learning.testCases;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.given;

public class TC003_PUT_UpdateARecord {

    public HashMap hm = new HashMap();

    @BeforeClass
    public void data()
    {
        //{"name":"test","salary":"123","age":"23"}
        hm.put("name", "test");
        hm.put("salary","123");
        hm.put("age","23");

        int id = 21;

        RestAssured.baseURI = "https://dummy.restapiexample.com/api/v1";
        RestAssured.basePath = "/update/"+id;

    }

    @Test
    public void updateEmployeeRecord()
    {
        given()
                .contentType("application/json")
                .body(hm)
                .when()
                    .put()
                .then()
                    .statusCode(200)
                    .log().all();
    }
}
