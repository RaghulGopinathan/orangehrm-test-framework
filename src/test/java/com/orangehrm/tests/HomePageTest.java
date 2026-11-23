package com.orangehrm.tests;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.utilities.ExtentManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomePageTest extends BaseClass {
    private HomePage homePage;

    @BeforeMethod
    public void setupPage(){
        homePage = new HomePage();
    }

    @Test (priority = 1)
    public void verifyHomePageHeader(){
        Assert.assertTrue(homePage.homePageHeader(),"HomePage header is not matching");
    }
}
