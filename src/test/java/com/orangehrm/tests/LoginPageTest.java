package com.orangehrm.tests;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.LoginPage;
//import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.DataProviders;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import javax.xml.crypto.Data;

public class LoginPageTest extends BaseClass {

    private ThreadLocal<LoginPage> loginPage = new ThreadLocal<>();
    SoftAssert softAssert = BaseClass.getSoftAssert();

    @BeforeMethod
    public void setupPage(){
        loginPage.set(new LoginPage());
    }

    @Test(priority = 1)
    public void verifyPageTitle(){
        Assert.assertTrue(loginPage.get().getPageTitle());
    }

    @Test(priority = 2,dataProvider = "validLoginData", dataProviderClass = DataProviders.class)
    public void verifyLoginTest(String username,String password){
        softAssert.assertTrue(loginPage.get().login(username,password));

    }

    @Test(priority = 3, dataProvider ="validLoginData", dataProviderClass = DataProviders.class)
    public void verifyLogoutTest(String username,String password){
        softAssert.assertTrue(loginPage.get().logout(username,password));
    }

    @Test(priority = 4, dataProvider = "invalidLoginData",dataProviderClass = DataProviders.class)
    public void verifyInvalidLoginTest(String username,String password){
        softAssert.assertTrue(loginPage.get().invalidLogin(username,password));
    }

}
