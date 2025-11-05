package com.learning.testCases;

import com.learning.utilities.VideoGame;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class TC009_VideoGameSerializableAndDeserializable
{
    @Test(priority = 1)
    public void testVideoGameSerializationWithXml()
    {

        VideoGame videoGame = new VideoGame();

        videoGame.setId(11);
        videoGame.setName("xyz123");
        videoGame.setCategory("Driving");
        videoGame.setReleaseDate("2025-11-05");
        videoGame.setReviewScore(60);
        videoGame.setRating("Three");

                given()
                    .contentType("application/xml")
                    .body(videoGame)
                .when()
                    .post("http://localhost:8080/app/videogames")
                .then()
                    .body("status", equalTo("Record Added Successfully"))
                    .log().all();

    }

    @Test(priority = 2)
    public void testVideoGameDeserializationWithXml()
    {

        VideoGame videoGame = get("http://localhost:8080/app/videogames/11").as(VideoGame.class);
        System.out.println(videoGame.toString());
    }
}
