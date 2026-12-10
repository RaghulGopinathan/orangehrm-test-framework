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
}

