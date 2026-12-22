package com.orangehrm.tests;

import com.orangehrm.base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BasicTest extends BaseClass {
    //configured ngrok and github webhook
    @Test
    public void basicTest() {
        String title = BaseClass.getDriver().getTitle();
        Assert.assertEquals(title,"OrangeHRM");
    }
}
