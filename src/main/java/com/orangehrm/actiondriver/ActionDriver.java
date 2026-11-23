package com.orangehrm.actiondriver;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ActionDriver{

    private WebDriver driver;
    private WebDriverWait wait;
    private static Logger logger;

    public ActionDriver(WebDriver driver) {
        logger = BaseClass.logger;
        this.driver = driver;
        int explicitWait = Integer.parseInt(BaseClass.getProp().getProperty("explicit.wait"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait)); //configuring wait object, The timer will start when I use until method, Here
        //the max wait time is 10s. This is of no use without the until method
        logger.info("ActionDriver initialization completed");

    }

    public void click(By by) {
        try {
            waitForElementToBeClickable(by);
            applyBorder(by,"green");
            logger.info("The element "+getElementDescription(by)+" is clicked.");
            ExtentManager.logStep("The element '"+getElementDescription(by)+"' is clicked.");
            applyBorder(by,"green");
            driver.findElement(by).click();
        }
        catch (Exception e){
            logger.error("Exception occurred: Unable to click the element '"+getElementDescription(by)+"'" +"\nMessage: "+e.getMessage());
            ExtentManager.logFail(driver,"Exception occurred! Refer logs for more details","Screenshot:");
        }


    }

    public void enterText(By by, String value) {
        try {
            waitForElementToBeVisible(by);
            applyBorder(by,"green");
            driver.findElement(by).clear();
            driver.findElement(by).sendKeys(value);
            logger.info("Entered Text for the element '"+getElementDescription(by)+"'");
            ExtentManager.logStep("Entered Text for the element '"+getElementDescription(by)+"'");
        }
        catch (Exception e){
            logger.error("Exception occurred: Unable to enter text on the element '"+getElementDescription(by)+"'" +"\nMessage: "+e.getMessage());
            ExtentManager.logFail(driver,"Exception occurred! Refer logs for more details","Screenshot:");
        }

    }

    public boolean compareText(By by, String expectedText){
        try {
            waitForElementToBeVisible(by);
            applyBorder(by,"green");
            String actualText=driver.findElement(by).getText();
            logger.info("Text compared for the element '"+getElementDescription(by)+"'");
            ExtentManager.logStep("Text compared for the element '"+getElementDescription(by)+"'");
            return actualText.equals(expectedText);
        }
        catch (Exception e){
            applyBorder(by,"red");
            logger.error("Unable to compare texts for the element '"+getElementDescription(by)+"'"+"\nMessage: "+e.getMessage());
            ExtentManager.logFail(driver,"Exception occurred! Refer logs for more details","Screenshot:");
            return false;
        }

    }

    public boolean isDisplayed(By by){
       try {
           waitForElementToBeVisible(by);
           applyBorder(by,"green");
           logger.info("The element '"+getElementDescription(by)+"' is displayed");
           ExtentManager.logStep("The element '"+getElementDescription(by)+"' is displayed");
           return driver.findElement(by).isDisplayed();
       }
       catch (Exception e)
       {
           applyBorder(by,"red");
           logger.error("Unable to check whether the element '"+getElementDescription(by)+"' is displayed"+"\nMessage: "+e.getMessage());
           ExtentManager.logFail(driver,"Exception occurred! Refer logs for more details","Screenshot");
           return false;
       }
    }

    public String getText(By by){
        waitForElementToBeVisible(by);
        return driver.findElement(by).getText();
    }

    public String getPageTitle(){
        return driver.getTitle();
    }

    public void waitForElementToBeClickable(By by) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(by)); //It waits maximum of 10 sec until the element becomes clickable else it throws timeout exception
            logger.info("Waiting for the element '"+getElementDescription(by)+"' to be clickable...");

        } catch (Exception e) {
            logger.error("Unable to wait while clicking for the element'"+getElementDescription(by)+"'"+"\nMessage: "+e.getMessage());
            ExtentManager.logFail(driver,"Exception occurred! Refer logs for more details","Screenshot");
        }
    }

    public void waitForElementToBeVisible(By by) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(by));
            logger.info("Waiting for the element '"+getElementDescription(by)+"' to be visible...");
        } catch (Exception e) {
            logger.error("Unable to wait while the element '"+getElementDescription(by)+"' is displayed"+"\nMessage: "+e.getMessage());
            ExtentManager.logFail(driver,"Exception occurred! Refer logs for more details","Screenshot");
        }
    }

// Methods that involves javascript
    public void scrollToElement(By by){
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement element = driver.findElement(by);
            js.executeScript("arguments[0].scrollIntoView(true)",element);
        }
        catch (Exception e){
            logger.error("Unable to scroll to element '"+getElementDescription(by)+"' "+e.getMessage());
            ExtentManager.logFail(driver,"Exception occurred! Refer logs for more details","Screenshot");
        }
    }

    public void waitForPageLoad(int timeOut){
        try {
            //wait.withTimeout() - Setting the maximum waiting time on your stopwatch. Earlier it will be the value of dynamicwait
            wait.withTimeout(Duration.ofSeconds(timeOut)).until(WebDriver -> ((JavascriptExecutor) WebDriver)
                    .executeScript("return document.readyState").equals("complete"));
        }
        catch (Exception e)
        {
            logger.error("Unable to wait till the page loads \nMessage: "+e.getMessage());
            ExtentManager.logFail(driver,"Exception occurred! Refer logs for more details","Screenshot");
        }
    }

    public String getElementDescription(By by)
    {
        WebElement webElement = driver.findElement(by);
        String name = webElement.getDomAttribute("name");
        String type = webElement.getDomAttribute("type");
        String placeholder = webElement.getDomAttribute("placeholder");
        String innerText = webElement.getText();
        String className = webElement.getDomAttribute("class");

        if (isElementNotNull(name))
            return name;
        else if(isElementNotNull(innerText))
            return innerText;
        else if(isElementNotNull(type))
            return type;
        else if(isElementNotNull(placeholder))
            return placeholder;
        else if (isElementNotNull(className))
            return className;
        else
            return "";

    }

    public boolean isElementNotNull(String element){
        if(element != null && !element.isEmpty())
            return true;
        else
            return false;
    }

    public void applyBorder(By by, String color){
        try {
            WebElement element = driver.findElement(by);
            String script = "arguments[0].style.border = '3px solid "+color+"'";
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript(script,element);
            logger.info("Border applied for the element '"+getElementDescription(by)+"'");
        }
        catch (Exception e)
        {
            logger.error("Unable to apply border \nMessage:"+e.getMessage());
            ExtentManager.logFail(driver,"Exception occurred! Refer logs for more details","Screenshot");
        }

    }

}
