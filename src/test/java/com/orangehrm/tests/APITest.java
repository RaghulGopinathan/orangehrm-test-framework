package com.orangehrm.tests;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.util.JSONPObject;
import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.APIUtility;
import com.orangehrm.utilities.ConfigReader;
import com.orangehrm.utilities.RetryAnalyzer;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;
import org.testng.asserts.SoftAssert;

import java.util.HashMap;
import java.util.Map;

public class APITest {
    APIUtility obj = new APIUtility();
    Faker faker = new Faker();
    SoftAssert softAssert = BaseClass.getSoftAssert();
    int empNumber;

    @Test (priority = 1)
    public void createEmployeeTest() throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();

        Map<String,String> data = new HashMap<>();
        data.put("firstName",faker.name().firstName());
        data.put("lastName",faker.name().lastName());

        String json = mapper.writeValueAsString(data);

        Response response = obj.postMethod(ConfigReader.getProp().getProperty("base_url")+"/api/v2/pim/employees",json);

        JSONObject obj = new JSONObject(response.asString());
        empNumber = obj.getJSONObject("data").getInt("empNumber");

        softAssert.assertEquals(response.getStatusCode(),201);
        softAssert.assertAll();
    }

    @Test (priority = 2, retryAnalyzer = RetryAnalyzer.class)
    public void getSingleEmployeeTest(){
        Response response = obj.getMethod(ConfigReader.getProp().getProperty("base_url")+"/api/v2/pim/employees"+"/6");
        System.out.println(response.body().asPrettyString());
        softAssert.assertEquals(response.getStatusCode(),500);
        softAssert.assertAll(); // we can use one softAssert.assertAll() for multiple softAsser within one test method
    }

    @Test (priority = 3)
    public void getAllEmployeeTest(){
        Response response = obj.getMethod(ConfigReader.getProp().getProperty("base_url")+"/api/v2/pim/employees");
        System.out.println(response.body().asPrettyString());
        softAssert.assertEquals(response.getStatusCode(),200);
        softAssert.assertAll();
    }


}
