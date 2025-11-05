package com.learning.testCases;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class TC004_DELETE_DeleteARecord {

    @Test
    public void deleteEmployeeRecord()
    {
        ///delete/719
        int id=719;
        RestAssured.baseURI = "https://dummy.restapiexample.com/api/v1";
        RestAssured.basePath = "/delete/"+id;

        Response response =
                given()
                .when()
                    .delete()
                .then()
                    .statusCode(200)
                    .assertThat().body("status", equalTo("success"))
                    .body("message",equalTo("Successfully! Record has been deleted"))
                    .statusLine("HTTP/1.1 200 OK")
                    .log().all()
                    .extract().response();

                String jsonAsString = response.asString();
                Assert.assertEquals(jsonAsString.contains("Successfully! Record has been deleted"), true);


    }
}
