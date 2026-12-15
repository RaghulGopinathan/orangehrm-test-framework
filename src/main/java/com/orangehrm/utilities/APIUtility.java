package com.orangehrm.utilities;

import com.orangehrm.base.BaseClass;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.Properties;

import static io.restassured.RestAssured.given;

public class APIUtility {


    public Response getMethod(String url){
        return RestAssured.given().header("Authorization","Bearer "+ ConfigReader.getProp().getProperty("bearer_token")).
                when().get(url);
    }

    public Response postMethod(String url,String json){
        return RestAssured.given()
                .header("Authorization","Bearer "+ ConfigReader.getProp().getProperty("bearer_token"))
                .contentType("application/json")
                .body(json)
                .when().post(url);
    }

    public Response putMethod(String url)
    {
        return RestAssured.given().header("Authorization","Bearer "+ ConfigReader.getProp().getProperty("bearer_token")).
                when().get(url);
    }

    public Response deleteMethod(String url)
    {
        return RestAssured.given().header("Authorization","Bearer "+ ConfigReader.getProp().getProperty("bearer_token")).
                when().get(url);
    }
}

