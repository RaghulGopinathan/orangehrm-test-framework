package com.orangehrm.tests;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.APIUtility;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class APITest extends BaseClass {
    APIUtility obj = new APIUtility();

    @Test
    public void testing(){
        Response response = obj.getMethod("http://localhost:8090/web/index.php/api/v2/admin/job-titles");
        System.out.println(response.getStatusCode());
    }

}
