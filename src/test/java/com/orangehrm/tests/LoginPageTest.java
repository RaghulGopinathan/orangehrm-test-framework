package com.orangehrm.tests;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.LoginPage;
//import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.DataProviders;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import javax.xml.crypto.Data;

public class LoginPageTest extends BaseClass {

    private ThreadLocal<LoginPage> loginPage = new ThreadLocal<>();

    @BeforeMethod
    public void setupPage(){
        loginPage.set(new LoginPage());
    }

    @Test(priority = 1)
    public void verifyPageTitle(){
        Assert.assertFalse(loginPage.get().getPageTitle());


        System.out.println("This statement will not get executed in case of Hard assertion");
    }

    @Test(priority = 2,dataProvider = "validLoginData", dataProviderClass = DataProviders.class)
    public void verifyLoginTest(String username,String password){
        loginPage.get().login(username,password);

    }

    @Test(priority = 3)
    public void verifyLogoutTest(){
        loginPage.get().logout(prop.getProperty("username"),prop.getProperty("password"));
    }

    @Test(priority = 4, dataProvider = "invalidLoginData",dataProviderClass = DataProviders.class)
    public void verifyInvalidLoginTest(String username,String password){
        boolean isInvalidLogin = loginPage.get().invalidLogin(username,password);
        Assert.assertTrue(isInvalidLogin,"Validation Failed!");
    }

}
