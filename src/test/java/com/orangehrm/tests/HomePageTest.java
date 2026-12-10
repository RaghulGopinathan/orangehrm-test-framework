package com.orangehrm.tests;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.ExtentManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomePageTest extends BaseClass {

    private ThreadLocal<HomePage> homePage = new ThreadLocal<>();
    private ThreadLocal<LoginPage> loginPage = new ThreadLocal<>();

    @BeforeMethod
    public void setupPage(){
        homePage.set(new HomePage());
        loginPage.set(new LoginPage());
    }

    @Test (priority = 1)
    public void verifyHomePage(){
        loginPage.get().login(prop.getProperty("username"),prop.getProperty("password"));
        Assert.assertTrue(homePage.get().verifyHomePage());
    }

    @Test (priority = 3)
    public void searchEmployee(){
        loginPage.get().login(prop.getProperty("username"),prop.getProperty("password"));
        Assert.assertTrue(homePage.get().searchEmployee("0002"));
    }
}
