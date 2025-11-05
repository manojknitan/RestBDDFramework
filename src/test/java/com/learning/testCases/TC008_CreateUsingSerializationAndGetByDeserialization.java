package com.learning.testCases;

import com.learning.utilities.Student;

import io.restassured.http.ContentType;
import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class TC008_CreateUsingSerializationAndGetByDeserialization {

    @Test(priority = 1)
    public void createRecordWithSerialization()
    {
        Student student = new Student();
        student.setAge(23);
        student.setName("test");
        student.setSalary(123);


                given()
                    .contentType(ContentType.JSON)
                    .body(student)
                .when()
                    .post("https://dummy.restapiexample.com/api/v1/create")
                .then()
                    .statusCode(200)
                    .and()
                    .assertThat()
                    .body("status", equalTo("success"));
    }

    @Test(priority = 2)
    public void getRecordWithDeserialization()
    {

        Student student =
                get("https://dummy.restapiexample.com/api/v1/employee/1").as(Student.class);
        Assert.assertEquals(student.getAge(), 23);
        Assert.assertEquals(student.getName(), "test");
        Assert.assertEquals(student.getSalary(), 123);
    }
}
