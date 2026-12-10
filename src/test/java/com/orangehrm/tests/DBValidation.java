package com.orangehrm.tests;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.ExtentManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.orangehrm.base.BaseClass.getSoftAssert;

public class DBValidation extends BaseClass {
    private ThreadLocal<HomePage> homePage = new ThreadLocal<>();
    private ThreadLocal<LoginPage> loginPage = new ThreadLocal<>();

    @BeforeMethod
    public void setupPage(){
        homePage.set(new HomePage());
        loginPage.set(new LoginPage());
    }

    @Test
    public void searchEmployee(){
        loginPage.get().login(prop.getProperty("username"),prop.getProperty("password"));

        getSoftAssert().assertTrue(homePage.get().searchEmployee("0002")); //The test will get passed
        getSoftAssert().assertTrue(homePage.get().searchEmployee("0003"));//The test will get failed and softAssert keeps track of all errors in a list
        getSoftAssert().assertTrue(homePage.get().searchEmployee("0002"));//The test will pass again
        getSoftAssert().assertTrue(homePage.get().searchEmployee("0004"));//The test will fail and softAssert keeps track of all errors in a list

        getSoftAssert().assertAll();//If i use this, testng will display all the errors stored in the softAssert list and the final test result would be false. But If I dont use this the entire test will pass and no error will be thrown
    }

}
